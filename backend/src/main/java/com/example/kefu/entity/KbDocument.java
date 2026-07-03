package com.example.kefu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("Kb_document")
public class KbDocument {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long categoryId;
    private String title;
    private String content;
    private String keywords;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
