package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.kefu.entity.KbDocument;
import com.example.kefu.service.KbDocumentService;
import com.example.kefu.service.KnowledgeToolService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
public class KnowledgeToolServiceImpl implements KnowledgeToolService {

    private static final String CACHE_KEY_PREFIX = "kefu:knowledge:";
    private static final Duration CACHE_TTL = Duration.ofMinutes(10);

    private final KbDocumentService kbDocumentService;
    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;

    public KnowledgeToolServiceImpl(KbDocumentService kbDocumentService,
                                    StringRedisTemplate stringRedisTemplate,
                                    ObjectMapper objectMapper){
        this.kbDocumentService = kbDocumentService;
        this.stringRedisTemplate = stringRedisTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<KbDocument> searchKnowledge(String question) {
        if (question == null || question.isBlank()) {
            return List.of();
        }

        String cacheKey = CACHE_KEY_PREFIX + question.trim();

        List<KbDocument> cacheResult = getFromCache(cacheKey);
        if(cacheResult != null){
            System.out.println("Redis缓存命中：" + cacheKey);
            return cacheResult;
        }

        List<String> keywords = extractKeywords(question);

        List<KbDocument> dbResult = kbDocumentService.list(
                new LambdaQueryWrapper<KbDocument>()
                        .eq(KbDocument::getStatus, 1)
                        .and(w -> {
                                    for (int i = 0; i < keywords.size(); i++) {
                                        String keyword = keywords.get(i);
                                        if (i > 0) {
                                            w.or();
                                        }
                                        w.like(KbDocument::getTitle, keyword)
                                                .or()
                                                .like(KbDocument::getKeywords, keyword)
                                                .or()
                                                .like(KbDocument::getContent, keyword);
                                    }
                        })
                        .last("LIMIT 3")
        );

        if (!dbResult.isEmpty()) {
            saveToCache(cacheKey, dbResult);
        }
            return dbResult;
    }

    private List<String> extractKeywords(String question) {
        List<String> keywords = new ArrayList<>();

        List<String> domainWords = List.of(
                "逾期", "罚款", "赔偿", "丢失",
                "续借", "借阅", "借书", "还书",
                "预约", "取消预约",
                "读者证", "办证", "挂失",
                "开放时间", "开门", "关门",
                "人工服务", "服务台",
                "登录", "密码", "重置密码",
                "借阅记录", "个人中心",
                "馆藏", "查询"
        );

        for (String word : domainWords) {
            if (question.contains(word)) {
                keywords.add(word);
            }
        }

        if (keywords.isEmpty()) {
            String cleaned = question
                    .replace("？", "")
                    .replace("?", "")
                    .replace("。", "")
                    .replace("，", "")
                    .replace(",", "")
                    .replace("怎么办", "")
                    .replace("如何", "")
                    .replace("怎么", "")
                    .replace("什么", "")
                    .trim();

            if (!cleaned.isBlank()) {
                keywords.add(cleaned);
            }
        }

        return keywords;
    }


    private List<KbDocument> getFromCache(String cacheKey){
        try{
            String json = stringRedisTemplate.opsForValue().get(cacheKey);
            if (json == null || json.isBlank()){
                return null;
            }
            return objectMapper.readValue(json, new TypeReference<List<KbDocument>>() {});
        }catch (Exception e){
            System.out.println("读取Redis缓存失败："+ e.getMessage());
            return null;
        }
     }

     private void saveToCache(String cacheKey,List<KbDocument> documents){
        try{
            String json = objectMapper.writeValueAsString(documents);
            stringRedisTemplate.opsForValue().set(cacheKey,json,CACHE_TTL);
            System.out.println("写入Redis缓存：" + cacheKey);
        }catch (Exception e){
            System.out.println("写入Redis缓存失败：" + e.getMessage());
        }
     }
}
