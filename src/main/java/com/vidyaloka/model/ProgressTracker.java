package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "progress_trackers")
public class ProgressTracker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDate trackingDate;

    private Integer studyHours; // Hours studied today

    private Integer quizzesCompleted;

    private Integer questionsAnswered;

    private Integer correctAnswers;

    private Integer notesCreated;

    private Integer flashcardsReviewed;

    private Integer bookmarksAdded;

    private Integer videosWatched;

    private Integer articlesRead;

    private String achievements; // Comma-separated achievement IDs

    private Integer streakDays; // Consecutive days of activity

    private LocalDate lastActiveDate;

    private Integer totalStudyHours; // Cumulative

    private Integer totalQuizzesCompleted; // Cumulative

    private Integer totalQuestionsAnswered; // Cumulative

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Constructors
    public ProgressTracker() {
        this.trackingDate = LocalDate.now();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.studyHours = 0;
        this.quizzesCompleted = 0;
        this.questionsAnswered = 0;
        this.correctAnswers = 0;
        this.notesCreated = 0;
        this.flashcardsReviewed = 0;
        this.bookmarksAdded = 0;
        this.videosWatched = 0;
        this.articlesRead = 0;
        this.streakDays = 0;
        this.totalStudyHours = 0;
        this.totalQuizzesCompleted = 0;
        this.totalQuestionsAnswered = 0;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getTrackingDate() {
        return trackingDate;
    }

    public void setTrackingDate(LocalDate trackingDate) {
        this.trackingDate = trackingDate;
    }

    public Integer getStudyHours() {
        return studyHours;
    }

    public void setStudyHours(Integer studyHours) {
        this.studyHours = studyHours;
    }

    public Integer getQuizzesCompleted() {
        return quizzesCompleted;
    }

    public void setQuizzesCompleted(Integer quizzesCompleted) {
        this.quizzesCompleted = quizzesCompleted;
    }

    public Integer getQuestionsAnswered() {
        return questionsAnswered;
    }

    public void setQuestionsAnswered(Integer questionsAnswered) {
        this.questionsAnswered = questionsAnswered;
    }

    public Integer getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(Integer correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public Integer getNotesCreated() {
        return notesCreated;
    }

    public void setNotesCreated(Integer notesCreated) {
        this.notesCreated = notesCreated;
    }

    public Integer getFlashcardsReviewed() {
        return flashcardsReviewed;
    }

    public void setFlashcardsReviewed(Integer flashcardsReviewed) {
        this.flashcardsReviewed = flashcardsReviewed;
    }

    public Integer getBookmarksAdded() {
        return bookmarksAdded;
    }

    public void setBookmarksAdded(Integer bookmarksAdded) {
        this.bookmarksAdded = bookmarksAdded;
    }

    public Integer getVideosWatched() {
        return videosWatched;
    }

    public void setVideosWatched(Integer videosWatched) {
        this.videosWatched = videosWatched;
    }

    public Integer getArticlesRead() {
        return articlesRead;
    }

    public void setArticlesRead(Integer articlesRead) {
        this.articlesRead = articlesRead;
    }

    public String getAchievements() {
        return achievements;
    }

    public void setAchievements(String achievements) {
        this.achievements = achievements;
    }

    public Integer getStreakDays() {
        return streakDays;
    }

    public void setStreakDays(Integer streakDays) {
        this.streakDays = streakDays;
    }

    public LocalDate getLastActiveDate() {
        return lastActiveDate;
    }

    public void setLastActiveDate(LocalDate lastActiveDate) {
        this.lastActiveDate = lastActiveDate;
    }

    public Integer getTotalStudyHours() {
        return totalStudyHours;
    }

    public void setTotalStudyHours(Integer totalStudyHours) {
        this.totalStudyHours = totalStudyHours;
    }

    public Integer getTotalQuizzesCompleted() {
        return totalQuizzesCompleted;
    }

    public void setTotalQuizzesCompleted(Integer totalQuizzesCompleted) {
        this.totalQuizzesCompleted = totalQuizzesCompleted;
    }

    public Integer getTotalQuestionsAnswered() {
        return totalQuestionsAnswered;
    }

    public void setTotalQuestionsAnswered(Integer totalQuestionsAnswered) {
        this.totalQuestionsAnswered = totalQuestionsAnswered;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
