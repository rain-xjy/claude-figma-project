package com.techauthored.service;

import com.techauthored.dto.ArticleDTO;
import com.techauthored.entity.Article;
import com.techauthored.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;

    public Page<ArticleDTO> getFeaturedArticles(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return articleRepository.findByIsFeaturedTrue(pageable)
                .map(this::toDTO);
    }

    public Page<ArticleDTO> getArticlesByCategory(Long categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return articleRepository.findByCategoryId(categoryId, pageable)
                .map(this::toDTO);
    }

    public List<ArticleDTO> getLatestArticles(int limit) {
        return articleRepository.findLatest(PageRequest.of(0, limit))
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ArticleDTO> getTrendingArticles(int limit) {
        return articleRepository.findTopByViews(PageRequest.of(0, limit))
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public ArticleDTO getArticleById(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));
        article.setViews(article.getViews() + 1);
        articleRepository.save(article);
        return toDTO(article);
    }

    private ArticleDTO toDTO(Article article) {
        ArticleDTO dto = new ArticleDTO();
        dto.setId(article.getId());
        dto.setTitle(article.getTitle());
        dto.setExcerpt(article.getExcerpt());
        dto.setContent(article.getContent());
        dto.setImage(article.getImage());
        dto.setCategoryId(article.getCategoryId());
        dto.setAuthorId(article.getAuthorId());
        dto.setViews(article.getViews());
        dto.setIsFeatured(article.getIsFeatured());
        dto.setCreatedAt(article.getCreatedAt());
        // Mock author data
        dto.setAuthor("技术作者");
        dto.setAuthorAvatar("https://api.dicebear.com/7.x/avataaars/svg?seed=techauthor");
        // Mock category data
        dto.setCategory("前端开发");
        return dto;
    }
}
