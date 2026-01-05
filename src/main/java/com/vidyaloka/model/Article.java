package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String summary;

    private String author;

    private LocalDateTime publishedDate;

    @Enumerated(EnumType.STRING)
    private ArticleCategory category;

    private String tags;

    private String imageUrl;

    private Boolean isLive = false;

    private Integer viewCount = 0;

    public enum ArticleCategory {
        EXAM_NEWS, ADMISSION_UPDATES, CAREER_GUIDANCE, COLLEGE_NEWS, SCHOLARSHIP_NEWS, 
        CURRENT_AFFAIRS, EDUCATION_NEWS, TECHNOLOGY_NEWS, GENERAL
    }

    // Constructors
    public Article() {
    }

    public Article(String title, String content, String summary, String author, LocalDateTime publishedDate,
            ArticleCategory category, String tags, String imageUrl, Boolean isLive) {
        this.title = title;
        this.content = content;
        this.summary = summary;
        this.author = author;
        this.publishedDate = publishedDate;
        this.category = category;
        this.tags = tags;
        this.imageUrl = imageUrl;
        this.isLive = isLive;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDateTime getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(LocalDateTime publishedDate) {
        this.publishedDate = publishedDate;
    }

    public ArticleCategory getCategory() {
        return category;
    }

    public void setCategory(ArticleCategory category) {
        this.category = category;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Boolean getIsLive() {
        return isLive;
    }

    public void setIsLive(Boolean isLive) {
        this.isLive = isLive;
    }

    public Integer getViewCount() {
        return viewCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }
}
