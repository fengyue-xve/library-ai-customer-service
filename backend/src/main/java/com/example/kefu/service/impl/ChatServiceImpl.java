package com.example.kefu.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.kefu.dto.ChatSendDTO;
import com.example.kefu.entity.AiCallLog;
import com.example.kefu.entity.AiConversation;
import com.example.kefu.entity.AiMessage;
import com.example.kefu.entity.KbDocument;
import com.example.kefu.service.*;
import com.example.kefu.vo.ResultVO;
import org.springframework.stereotype.Service;
import com.example.kefu.utils.PromptBuilder;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService {

    private final AiConversationService conversationService;
    private final AiMessageService messageService;
    private final AiService aiService;
    private final AiCallLogService aiCallLogService;
    private final KnowledgeToolService knowledgeToolService;

    public ChatServiceImpl(AiConversationService conversationService,
                           AiMessageService messageService,
                           AiService aiService,
                           AiCallLogService aiCallLogService,
                           KnowledgeToolService knowledgeToolService){
        this.conversationService = conversationService;
        this.messageService = messageService;
        this.aiService = aiService;
        this.aiCallLogService = aiCallLogService;
        this.knowledgeToolService = knowledgeToolService;
    }

    @Override
    public ResultVO<?> send(Long userId, ChatSendDTO dto){
        if (dto == null || dto.getConversationId() == null){
            return ResultVO.fail("会话ID不能为空");
        }
        if(dto.getContent() == null || dto.getContent().isBlank()){
            return ResultVO.fail("消息内容不能为空");
        }

        AiConversation conversation = conversationService.getById(dto.getConversationId());
        if(conversation == null){
            return ResultVO.fail("会话不存在");
        }
        if (!conversation.getUserId().equals(userId)){
            return ResultVO.fail("无权操作该会话");
        }

        AiMessage userMessage = new AiMessage();
        userMessage.setConversationId(dto.getConversationId());
        userMessage.setRole("USER");
        userMessage.setContent(dto.getContent());
        userMessage.setCreateTime(LocalDateTime.now());
        messageService.save(userMessage);

        List<AiMessage> history = messageService.list(
                new LambdaQueryWrapper<AiMessage>()
                        .eq(AiMessage::getConversationId, dto.getConversationId())
                        .orderByAsc(AiMessage::getCreateTime)
                        .last("LIMIT 10")
        );

        List<KbDocument> docs = knowledgeToolService.searchKnowledge(dto.getContent());


        long startTime = System.currentTimeMillis();
        Integer knowledgeCount = docs == null ? 0 :docs.size();
        String answer;
        String errorMessage = null;
        int status = 1;

        try{
            String prompt = PromptBuilder.buildLibraryCustomerServicePrompt(
                    dto.getContent(),
                    history,
                    docs
            );
            answer = aiService.chat(prompt);

            AiMessage assistantMessage = new AiMessage();
            assistantMessage.setConversationId(dto.getConversationId());
            assistantMessage.setRole("ASSISTANT");
            assistantMessage.setContent(answer);
            assistantMessage.setCreateTime(LocalDateTime.now());
            messageService.save(assistantMessage);

            if(conversation.getTitle()==null
                ||conversation.getTitle().isBlank()
                ||"新对话".equals(conversation.getTitle())){
                conversation.setTitle(buildTitle(dto.getContent()));
                conversation.setUpdateTime(LocalDateTime.now());
                conversationService.updateById(conversation);
            }
            }catch(Exception e){
                status = 0;
                errorMessage = e.getMessage();
                answer = "系统暂时无法回答，请稍后再试";
            }

            long costTime = System.currentTimeMillis() - startTime;

            AiCallLog log = new AiCallLog();
            log.setUserId(userId);
            log.setConversationId(dto.getConversationId());
            log.setQuestion(dto.getContent());
            log.setAnswer(answer);
            log.setKnowledgeCount(knowledgeCount);
            log.setStatus(status);
            log.setErrorMessage(errorMessage);
            log.setCostTimeMs(costTime);
            log.setCreateTime(LocalDateTime.now());
            aiCallLogService.save(log);

            Map<String,Object> result =new HashMap<>();
            result.put("conversationId",dto.getConversationId());
            result.put("answer",answer);
            return ResultVO.success("发送成功",result);

    }

            private String buildTitle (String content){
                if (content == null || content.isBlank()) {
                    return "新对话";
                }
                String title = content.trim();
                return title.length() > 20 ? title.substring(0, 20) : title;
            }

        }

