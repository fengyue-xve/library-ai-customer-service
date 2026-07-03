package com.example.kefu.service;

import com.example.kefu.dto.ChatSendDTO;
import com.example.kefu.vo.ResultVO;

public interface ChatService {
    ResultVO<?> send(Long userId, ChatSendDTO dto);
}
