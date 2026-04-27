package com.techauthored.controller;

import com.techauthored.dto.ApiResponse;
import com.techauthored.dto.ArticleDTO;
import com.techauthored.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/articles")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping("/featured")
    public ApiResponse<Page<ArticleDTO>> getFeaturedArticles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(articleService.getFeaturedArticles(page, size));
    }

    @GetMapping("/latest")
    public ApiResponse<List<ArticleDTO>> getLatestArticles(
            @RequestParam(defaultValue = "10") int limit) {
        return ApiResponse.success(articleService.getLatestArticles(limit));
    }

    @GetMapping("/trending")
    public ApiResponse<List<ArticleDTO>> getTrendingArticles(
            @RequestParam(defaultValue = "5") int limit) {
        return ApiResponse.success(articleService.getTrendingArticles(limit));
    }

    @GetMapping("/category/{categoryId}")
    public ApiResponse<Page<ArticleDTO>> getArticlesByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(articleService.getArticlesByCategory(categoryId, page, size));
    }

    @GetMapping("/{id}")
    public ApiResponse<ArticleDTO> getArticleById(@PathVariable Long id) {
        return ApiResponse.success(articleService.getArticleById(id));
    }
}
