package com.example.kefu.controller;

import com.example.kefu.dto.ChatSendDTO;
import com.example.kefu.service.ChatService;
import com.example.kefu.vo.ResultVO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;


    public ChatController(ChatService chatService){
        this.chatService = chatService;
    }

    @PostMapping("/send")
    public ResultVO<?> send(@RequestBody ChatSendDTO dto,
                            @RequestAttribute("userId") Long userId){
        return chatService.send(userId,dto);
    }
}
