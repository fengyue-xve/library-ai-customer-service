package com.example.kefu.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.kefu.entity.AiCallLog;
import com.example.kefu.service.AiCallLogService;
import com.example.kefu.vo.ResultVO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai/log")
public class AiCallLogController {

    private final AiCallLogService aiCallLogService;

    public AiCallLogController(AiCallLogService aiCallLogService) {
        this.aiCallLogService = aiCallLogService;
    }

    @GetMapping("/list")
    public ResultVO<?> list(@RequestAttribute("userId") Long userId) {
        return ResultVO.success(
                aiCallLogService.list(
                        new LambdaQueryWrapper<AiCallLog>()
                                .eq(AiCallLog::getUserId, userId)
                                .orderByDesc(AiCallLog::getCreateTime)
                )
        );
    }
}