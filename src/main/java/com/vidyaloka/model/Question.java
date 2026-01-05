package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User askedBy;

    private LocalDateTime askedDate;

    @Enumerated(EnumType.STRING)
    private QuestionCategory category;

    private String tags;

    private Integer viewCount = 0;

    private Integer upvotes = 0;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
    private List<Answer> answers = new ArrayList<>();

    public enum QuestionCategory {
        ADMISSION, EXAM, COURSE, PLACEMENT, SCHOLARSHIP, GENERAL
    }

    // Constructors
    public Question() {
    }

    public Question(String title, String content, User askedBy, LocalDateTime askedDate,
            QuestionCategory category, String tags) {
        this.title = title;
        this.content = content;
        this.askedBy = askedBy;
        this.askedDate = askedDate;
        this.category = category;
        this.tags = tags;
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

    public User getAskedBy() {
        return askedBy;
    }

    public void setAskedBy(User askedBy) {
        this.askedBy = askedBy;
    }

    public LocalDateTime getAskedDate() {
        return askedDate;
    }

    public void setAskedDate(LocalDateTime askedDate) {
        this.askedDate = askedDate;
    }

    public QuestionCategory getCategory() {
        return category;
    }

    public void setCategory(QuestionCategory category) {
        this.category = category;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public Integer getViewCount() {
        return viewCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }

    public Integer getUpvotes() {
        return upvotes;
    }

    public void setUpvotes(Integer upvotes) {
        this.upvotes = upvotes;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }
}
