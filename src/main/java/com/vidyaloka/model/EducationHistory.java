package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Model to track student's complete education history
 */
@Entity
@Table(name = "education_history")
public class EducationHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String level; // e.g., "10th", "12th", "B.Tech", "MBA"

    @Column(nullable = false)
    private String qualification; // e.g., "CBSE 10th", "B.Tech Computer Science"

    @Column(name = "board_or_university")
    private String boardOrUniversity; // e.g., "CBSE", "IIT Delhi"

    @Column(name = "institution_name")
    private String institutionName; // School/College name

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "completion_status")
    @Enumerated(EnumType.STRING)
    private CompletionStatus completionStatus;

    @Column(name = "percentage_or_cgpa")
    private Double percentageOrCgpa;

    @Column(name = "stream_or_specialization")
    private String streamOrSpecialization; // e.g., "Science", "Computer Science"

    @Column(name = "year_of_passing")
    private Integer yearOfPassing;

    @Column(columnDefinition = "TEXT")
    private String achievements; // Awards, honors, etc.

    @Column(name = "is_current")
    private Boolean isCurrent = false; // Is this the current education level?

    public enum CompletionStatus {
        COMPLETED, ONGOING, DROPPED, TRANSFERRED
    }

    public EducationHistory() {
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

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getBoardOrUniversity() {
        return boardOrUniversity;
    }

    public void setBoardOrUniversity(String boardOrUniversity) {
        this.boardOrUniversity = boardOrUniversity;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public void setInstitutionName(String institutionName) {
        this.institutionName = institutionName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public CompletionStatus getCompletionStatus() {
        return completionStatus;
    }

    public void setCompletionStatus(CompletionStatus completionStatus) {
        this.completionStatus = completionStatus;
    }

    public Double getPercentageOrCgpa() {
        return percentageOrCgpa;
    }

    public void setPercentageOrCgpa(Double percentageOrCgpa) {
        this.percentageOrCgpa = percentageOrCgpa;
    }

    public String getStreamOrSpecialization() {
        return streamOrSpecialization;
    }

    public void setStreamOrSpecialization(String streamOrSpecialization) {
        this.streamOrSpecialization = streamOrSpecialization;
    }

    public Integer getYearOfPassing() {
        return yearOfPassing;
    }

    public void setYearOfPassing(Integer yearOfPassing) {
        this.yearOfPassing = yearOfPassing;
    }

    public String getAchievements() {
        return achievements;
    }

    public void setAchievements(String achievements) {
        this.achievements = achievements;
    }

    public Boolean getIsCurrent() {
        return isCurrent;
    }

    public void setIsCurrent(Boolean isCurrent) {
        this.isCurrent = isCurrent;
    }
}

