package com.vidyaloka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student_profiles")
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "current_education_level")
    private String currentEducationLevel; // e.g., "12th", "Graduate", "Post Graduate"

    @Column(name = "qualification_percentage")
    private Double qualificationPercentage; // e.g., 85.5

    @Column(name = "qualification_name")
    private String qualificationName; // e.g., "CBSE 12th", "B.Tech Computer Science"

    @Column(name = "board_university")
    private String boardOrUniversity; // e.g., "CBSE", "State Board", "University Name"

    @Column(name = "stream_field")
    private String streamOrField; // e.g., "Science", "Commerce", "Arts", "Engineering", "Medical"

    @Column(name = "interested_field")
    private String interestedField; // e.g., "Engineering", "Medical", "MBA", "Arts"

    @Column(name = "interests", columnDefinition = "TEXT")
    private String interests; // Comma-separated list of interests: "Engineering,AI,Robotics,Data Science"

    @Column(name = "exam_scores")
    private String examScores; // JSON string or comma-separated, e.g., "JEE:5000,NEET:250"

    @Column(name = "preferred_location")
    private String preferredLocation; // e.g., "Delhi", "Mumbai", "Any"

    @Column(name = "budget_range")
    private String budgetRange; // e.g., "500000-1000000", "Below 500000"

    @Column(name = "career_goals", columnDefinition = "TEXT")
    private String careerGoals; // e.g., "Software Engineer, Research, Entrepreneurship"

    @Column(name = "skills", columnDefinition = "TEXT")
    private String skills; // Comma-separated: "Programming,Mathematics,Leadership"

    public StudentProfile() {
    }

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

    public String getCurrentEducationLevel() {
        return currentEducationLevel;
    }

    public void setCurrentEducationLevel(String currentEducationLevel) {
        this.currentEducationLevel = currentEducationLevel;
    }

    public Double getQualificationPercentage() {
        return qualificationPercentage;
    }

    public void setQualificationPercentage(Double qualificationPercentage) {
        this.qualificationPercentage = qualificationPercentage;
    }

    public String getQualificationName() {
        return qualificationName;
    }

    public void setQualificationName(String qualificationName) {
        this.qualificationName = qualificationName;
    }

    public String getBoardOrUniversity() {
        return boardOrUniversity;
    }

    public void setBoardOrUniversity(String boardOrUniversity) {
        this.boardOrUniversity = boardOrUniversity;
    }

    public String getStreamOrField() {
        return streamOrField;
    }

    public void setStreamOrField(String streamOrField) {
        this.streamOrField = streamOrField;
    }

    public String getInterestedField() {
        return interestedField;
    }

    public void setInterestedField(String interestedField) {
        this.interestedField = interestedField;
    }

    public String getExamScores() {
        return examScores;
    }

    public void setExamScores(String examScores) {
        this.examScores = examScores;
    }

    public String getPreferredLocation() {
        return preferredLocation;
    }

    public void setPreferredLocation(String preferredLocation) {
        this.preferredLocation = preferredLocation;
    }

    public String getBudgetRange() {
        return budgetRange;
    }

    public void setBudgetRange(String budgetRange) {
        this.budgetRange = budgetRange;
    }

    public String getInterests() {
        return interests;
    }

    public void setInterests(String interests) {
        this.interests = interests;
    }

    public String getCareerGoals() {
        return careerGoals;
    }

    public void setCareerGoals(String careerGoals) {
        this.careerGoals = careerGoals;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }
}
