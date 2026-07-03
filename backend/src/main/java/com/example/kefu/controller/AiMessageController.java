package com.example.kefu.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.kefu.entity.AiConversation;
import com.example.kefu.entity.AiMessage;
import com.example.kefu.service.AiConversationService;
import com.example.kefu.service.AiMessageService;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AiMessageController {

    @Autowired
    private AiMessageService messageService;

    @Autowired
    private AiConversationService conversationService;

    @PostMapping("/message")
    public ResultVO<?> add(@RequestBody AiMessage message,
                           @RequestAttribute("userId") Long userId){
        AiConversation conversation = conversationService.getById((message.getConversationId()));
        if(conversation==null){
            return ResultVO.fail("会话不存在");
        }
        if (!conversation.getUserId().equals(userId)){
            return ResultVO.fail("无权操作该会话");
        }
        messageService.save(message);
        return ResultVO.success("保存成功",message);
    }


    @GetMapping("/conversation/{conversationId}/messages")
    public ResultVO<?> list(@PathVariable Long conversationId,
                           @RequestAttribute("userId") Long userId){
        AiConversation conversation = conversationService.getById(conversationId);
        if(conversation==null){
            return ResultVO.fail("会话不存在");
        }
        if (!conversation.getUserId().equals(userId)){
            return ResultVO.fail("无权查看该会话");
        }
        return ResultVO.success(
                messageService.list(
                        new LambdaQueryWrapper<AiMessage>()
                                .eq(AiMessage::getConversationId,conversationId)
                                .orderByAsc(AiMessage::getCreateTime)
                )
        );
    }

    @DeleteMapping("/conversation/{conversationId}/messages")
    public ResultVO<?> deleteByConversation(@PathVariable Long conversationId,
                                            @RequestAttribute("userId") Long userId){
        AiConversation conversation = conversationService.getById(conversationId);
        if(conversation == null){
            return ResultVO.fail("会话不存在");
        }
        if(!conversation.getUserId().equals(userId)){
            return ResultVO.fail("无权删除该会话消息");
        }

        messageService.remove(
                new LambdaQueryWrapper<AiMessage>()
                        .eq(AiMessage::getConversationId,conversationId)
        );
        return ResultVO.success("删除成功",null);
    }
}
