package com.example.kefu.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("kb_category")
public class KbCategory {
    @TableId(type = IdType.AUTO)

    private Long id;

    private String name;

    private Long parentId;

    private Integer sortOrder;

    private LocalDateTime createTime;

}
