package com.example.kefu.dto;

import lombok.Data;

@Data
public class KbDocumentDTO {
    private Long id;
    private Long categoryId;
    private String title;
    private String content;
    private String keywords;
    private Integer status;
}