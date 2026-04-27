package com.techauthored.repository;

import com.techauthored.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Page<Article> findByIsFeaturedTrue(Pageable pageable);
    Page<Article> findByCategoryId(Long categoryId, Pageable pageable);
    Page<Article> findByAuthorId(Long authorId, Pageable pageable);

    @Query("SELECT a FROM Article a ORDER BY a.views DESC")
    List<Article> findTopByViews(Pageable pageable);

    @Query("SELECT a FROM Article a ORDER BY a.createdAt DESC")
    List<Article> findLatest(Pageable pageable);
}
