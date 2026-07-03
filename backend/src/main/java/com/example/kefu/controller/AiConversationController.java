package com.example.kefu.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.kefu.entity.AiConversation;
import com.example.kefu.service.AiConversationService;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conversation")
public class AiConversationController {

    @Autowired
    private AiConversationService conversationService;

    @PostMapping
    public ResultVO<?> create(@RequestAttribute("userId") Long userId) {
        AiConversation conversation = new AiConversation();
        conversation.setUserId(userId);
        conversation.setTitle("新对话");
        conversationService.save(conversation);
        return ResultVO.success("创建成功", conversation);
    }

    @GetMapping("/list")
    public ResultVO<?> list(@RequestAttribute("userId") Long userId) {
        return ResultVO.success(conversationService.list(
                new LambdaQueryWrapper<AiConversation>()
                        .eq(AiConversation::getUserId, userId)
                        .orderByDesc(AiConversation::getUpdateTime)
        ));
    }

    @GetMapping("/{id}")
    public ResultVO<?> detail(@PathVariable Long id) {
        AiConversation conversation = conversationService.getById(id);
        if(conversation == null){
            return ResultVO.fail("会话不存在");
        }
        return ResultVO.success(conversation);
    }

    @PutMapping("/{id}")
    public ResultVO<?> updateTitle(@PathVariable Long id,
                                   @RequestParam String title){
        AiConversation conversation = conversationService.getById(id);
        if(conversation == null){
            return ResultVO.fail("会话不存在");
        }
        conversation.setTitle(title);
        conversationService.updateById(conversation);
        return  ResultVO.success("修改成功",null);
    }

    @DeleteMapping("/{id}")
    public ResultVO<?> delete(@PathVariable Long id) {
        AiConversation conversation = conversationService.getById(id);
        if(conversation == null){
            return ResultVO.fail("会话不存在");
        }
        conversationService.removeById(id);
        return ResultVO.success("删除成功", null);
    }
}