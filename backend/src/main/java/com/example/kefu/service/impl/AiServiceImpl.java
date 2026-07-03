package com.example.kefu.service.impl;

import com.example.kefu.service.AiService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiServiceImpl implements AiService {

    private final ObjectMapper objectMapper;
    @Value("${ai.api-key}")
    private String apiKey;

    @Value("${ai.base-url:https://api.deepseek.com/v1}")
    private String baseUrl;

    @Value("${ai.model:deepseek-chat}")
    private String model;

    private final RestTemplate restTemplate;

    public AiServiceImpl(RestTemplate restTemplate, ObjectMapper objectMapper){
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }
    @Override
    public String chat (String prompt){
        if(apiKey == null || apiKey.isBlank()){
            return "AI接口未配置，请在 application.yml 中配置ai.api-key";
        }

        try{
            Map<String,Object> body = new HashMap();
            body.put("model",model);
            body.put("messages", List.of(
                    Map.of("role","user","content",prompt)
            ));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            HttpEntity<Map<String,Object>> entity = new HttpEntity<>(body,headers);
            ResponseEntity<String> response = restTemplate.postForEntity(
                    baseUrl + "/chat/completions",
                    entity,
                    String.class
            );

            JsonNode root = objectMapper.readTree(response.getBody());
            JsonNode content = root.path("choices").path(0).path("message").path("content");

            if(!content.isMissingNode()){
                return content.asText();
            }
            return "AI返回解析失败";
        }catch(Exception e){
            return "AI调用失败：" + e.getMessage();
        }
    }
}
