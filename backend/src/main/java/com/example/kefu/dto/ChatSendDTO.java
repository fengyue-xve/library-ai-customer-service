package com.example.kefu.dto;

import lombok.Data;

@Data
public class ChatSendDTO {
    private Long conversationId;
    private String content;
}
