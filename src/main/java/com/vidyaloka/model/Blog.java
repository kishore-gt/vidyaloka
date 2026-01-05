package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "blogs")
public class Blog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String videoUrl; // YouTube URL, Vimeo URL, or direct video URL

    @Column(columnDefinition = "TEXT")
    private String thumbnailUrl; // Thumbnail image for video

    private String author;

    @ManyToOne
    @JoinColumn(name = "institution_id")
    private Institution institution; // Optional: if blog is from an institution

    @Enumerated(EnumType.STRING)
    private BlogCategory category;

    @Enumerated(EnumType.STRING)
    private BlogType type; // VIDEO, TEXT, HYBRID

    private String tags;

    private LocalDateTime publishedDate;

    private Boolean isPublished = false;

    private Boolean isFeatured = false;

    private Integer viewCount = 0;

    private Integer likesCount = 0;

    private Integer durationMinutes; // Video duration in minutes

    private String level; // BEGINNER, INTERMEDIATE, ADVANCED

    private String language = "English";

    public enum BlogCategory {
        EXAM_PREPARATION, CAREER_GUIDANCE, STUDY_TIPS, MOTIVATION,
        SUCCESS_STORIES, TECHNOLOGY, SKILL_DEVELOPMENT, CURRENT_AFFAIRS,
        SUBJECT_TUTORIAL, COLLEGE_LIFE, ADMISSION_GUIDE, SCHOLARSHIP_INFO,
        GENERAL
    }

    public enum BlogType {
        VIDEO, // Video blog/vlog
        TEXT,  // Text blog with images
        HYBRID // Text + embedded video
    }

    public Blog() {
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Institution getInstitution() {
        return institution;
    }

    public void setInstitution(Institution institution) {
        this.institution = institution;
    }

    public BlogCategory getCategory() {
        return category;
    }

    public void setCategory(BlogCategory category) {
        this.category = category;
    }

    public BlogType getType() {
        return type;
    }

    public void setType(BlogType type) {
        this.type = type;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public LocalDateTime getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(LocalDateTime publishedDate) {
        this.publishedDate = publishedDate;
    }

    public Boolean getIsPublished() {
        return isPublished;
    }

    public void setIsPublished(Boolean isPublished) {
        this.isPublished = isPublished;
    }

    public Boolean getIsFeatured() {
        return isFeatured;
    }

    public void setIsFeatured(Boolean isFeatured) {
        this.isFeatured = isFeatured;
    }

    public Integer getViewCount() {
        return viewCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }

    public Integer getLikesCount() {
        return likesCount;
    }

    public void setLikesCount(Integer likesCount) {
        this.likesCount = likesCount;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
