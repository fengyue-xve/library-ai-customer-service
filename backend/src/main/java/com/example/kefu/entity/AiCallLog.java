package com.example.kefu.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Data
@TableName("ai_call_log")
public class AiCallLog {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;
    private Long conversationId;
    private String question;
    private String answer;
    private Integer knowledgeCount;
    private Integer status;
    private String errorMessage;
    private Long costTimeMs;
    private LocalDateTime createTime;
}
