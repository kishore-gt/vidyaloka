package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "live_updates")
public class LiveUpdate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    private UpdateCategory category;

    @ManyToOne
    @JoinColumn(name = "exam_id")
    private Exam exam;

    private LocalDateTime publishedAt;
    private Boolean isLive = true;
    private Integer priority = 0;

    public enum UpdateCategory {
        EXAM_RESULT, EXAM_DATE, ADMISSION, CUTOFF, GENERAL
    }

    // Constructors
    public LiveUpdate() {
    }

    public LiveUpdate(String title, String content, UpdateCategory category, 
                     Exam exam, LocalDateTime publishedAt) {
        this.title = title;
        this.content = content;
        this.category = category;
        this.exam = exam;
        this.publishedAt = publishedAt;
        this.isLive = true;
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

    public UpdateCategory getCategory() {
        return category;
    }

    public void setCategory(UpdateCategory category) {
        this.category = category;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }

    public LocalDateTime getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(LocalDateTime publishedAt) {
        this.publishedAt = publishedAt;
    }

    public Boolean getIsLive() {
        return isLive;
    }

    public void setIsLive(Boolean isLive) {
        this.isLive = isLive;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}

