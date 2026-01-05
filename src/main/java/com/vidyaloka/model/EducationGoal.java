package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Model to track student's education goals and milestones
 */
@Entity
@Table(name = "education_goals")
public class EducationGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String title; // e.g., "Get admission in IIT", "Score 95% in 12th"

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "goal_type")
    @Enumerated(EnumType.STRING)
    private GoalType goalType;

    @Column(name = "target_date")
    private LocalDate targetDate;

    @Column(name = "completion_date")
    private LocalDate completionDate;

    @Column(name = "is_completed")
    private Boolean isCompleted = false;

    @Column(name = "priority")
    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Column(name = "progress_percentage")
    private Integer progressPercentage = 0;

    @Column(name = "milestones", columnDefinition = "TEXT")
    private String milestones; // JSON or comma-separated milestones

    @Column(name = "related_institution_id")
    private Long relatedInstitutionId;

    @Column(name = "related_course_id")
    private Long relatedCourseId;

    @Column(name = "related_exam_id")
    private Long relatedExamId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum GoalType {
        ADMISSION, EXAM_SCORE, SKILL_DEVELOPMENT, SCHOLARSHIP, CAREER, ACADEMIC_PERFORMANCE
    }

    public enum Priority {
        HIGH, MEDIUM, LOW
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public EducationGoal() {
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

    public GoalType getGoalType() {
        return goalType;
    }

    public void setGoalType(GoalType goalType) {
        this.goalType = goalType;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(LocalDate completionDate) {
        this.completionDate = completionDate;
    }

    public Boolean getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(Boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Integer getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(Integer progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public String getMilestones() {
        return milestones;
    }

    public void setMilestones(String milestones) {
        this.milestones = milestones;
    }

    public Long getRelatedInstitutionId() {
        return relatedInstitutionId;
    }

    public void setRelatedInstitutionId(Long relatedInstitutionId) {
        this.relatedInstitutionId = relatedInstitutionId;
    }

    public Long getRelatedCourseId() {
        return relatedCourseId;
    }

    public void setRelatedCourseId(Long relatedCourseId) {
        this.relatedCourseId = relatedCourseId;
    }

    public Long getRelatedExamId() {
        return relatedExamId;
    }

    public void setRelatedExamId(Long relatedExamId) {
        this.relatedExamId = relatedExamId;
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
}

