package com.techauthored.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ArticleDTO {
    private Long id;
    private String title;
    private String excerpt;
    private String content;
    private String image;
    private String category;
    private Long categoryId;
    private String author;
    private Long authorId;
    private String authorAvatar;
    private Integer views;
    private Boolean isFeatured;
    private LocalDateTime createdAt;
}
