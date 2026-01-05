package com.vidyaloka.repository;

import com.vidyaloka.model.Article;
import com.vidyaloka.model.Article.ArticleCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findByCategory(ArticleCategory category);

    @Query("SELECT a FROM Article a WHERE a.isLive = true ORDER BY a.publishedDate DESC")
    List<Article> findLiveArticles();

    @Query("SELECT a FROM Article a ORDER BY a.publishedDate DESC")
    List<Article> findAllOrderByPublishedDateDesc();

    List<Article> findTop10ByOrderByPublishedDateDesc();

    List<Article> findByTitleContainingIgnoreCase(String title);

    List<Article> findByTitle(String title);

    @Query("SELECT a FROM Article a WHERE a.tags LIKE %:keyword% OR a.title LIKE %:keyword% OR a.content LIKE %:keyword%")
    List<Article> findByKeyword(String keyword);
}
