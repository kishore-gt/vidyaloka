package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_challenges")
public class DailyChallenge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDate challengeDate;

    @Enumerated(EnumType.STRING)
    private ChallengeType type;

    private String targetValue; // e.g., "10 quizzes", "5 hours study", "20 questions"

    private Integer rewardPoints; // Points for completing

    private String rewardBadge; // Badge name

    private Boolean isActive = true;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL)
    private java.util.List<ChallengeCompletion> completions = new java.util.ArrayList<>();

    public enum ChallengeType {
        QUIZ_COMPLETION, STUDY_HOURS, QUESTIONS_ANSWERED,
        NOTES_CREATED, FLASHCARDS_REVIEWED, VIDEOS_WATCHED,
        ARTICLES_READ, STREAK_MAINTENANCE, PERFECT_SCORE,
        DAILY_LOGIN
    }

    // Constructors
    public DailyChallenge() {
        this.challengeDate = LocalDate.now();
        this.createdAt = LocalDateTime.now();
        this.rewardPoints = 10;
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

    public LocalDate getChallengeDate() {
        return challengeDate;
    }

    public void setChallengeDate(LocalDate challengeDate) {
        this.challengeDate = challengeDate;
    }

    public ChallengeType getType() {
        return type;
    }

    public void setType(ChallengeType type) {
        this.type = type;
    }

    public String getTargetValue() {
        return targetValue;
    }

    public void setTargetValue(String targetValue) {
        this.targetValue = targetValue;
    }

    public Integer getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(Integer rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    public String getRewardBadge() {
        return rewardBadge;
    }

    public void setRewardBadge(String rewardBadge) {
        this.rewardBadge = rewardBadge;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public java.util.List<ChallengeCompletion> getCompletions() {
        return completions;
    }

    public void setCompletions(java.util.List<ChallengeCompletion> completions) {
        this.completions = completions;
    }
}
