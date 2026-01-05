package com.vidyaloka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "nursery_schools")
public class NurserySchool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "institution_id", nullable = false)
    private Institution institution;

    @Column(columnDefinition = "TEXT")
    private String curriculum; // Montessori, Playway, CBSE, ICSE, etc.

    private Integer minAge; // Minimum age for admission

    private Integer maxAge; // Maximum age

    private String playArea; // Indoor/Outdoor play area details

    @Column(columnDefinition = "TEXT")
    private String activities; // Activities offered

    @Column(columnDefinition = "TEXT")
    private String safetyMeasures; // Safety and security measures

    private Boolean hasTransport; // School bus facility

    private Boolean hasMeals; // Meal facility

    private Boolean hasDayCare; // Day care facility

    private String teacherStudentRatio; // e.g., "1:10"

    @Column(columnDefinition = "TEXT")
    private String admissionCriteria; // Admission requirements

    private String sessionTimings; // Morning/Afternoon/Full day

    @Column(columnDefinition = "TEXT")
    private String specialPrograms; // Special programs for early childhood development

    public NurserySchool() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Institution getInstitution() {
        return institution;
    }

    public void setInstitution(Institution institution) {
        this.institution = institution;
    }

    public String getCurriculum() {
        return curriculum;
    }

    public void setCurriculum(String curriculum) {
        this.curriculum = curriculum;
    }

    public Integer getMinAge() {
        return minAge;
    }

    public void setMinAge(Integer minAge) {
        this.minAge = minAge;
    }

    public Integer getMaxAge() {
        return maxAge;
    }

    public void setMaxAge(Integer maxAge) {
        this.maxAge = maxAge;
    }

    public String getPlayArea() {
        return playArea;
    }

    public void setPlayArea(String playArea) {
        this.playArea = playArea;
    }

    public String getActivities() {
        return activities;
    }

    public void setActivities(String activities) {
        this.activities = activities;
    }

    public String getSafetyMeasures() {
        return safetyMeasures;
    }

    public void setSafetyMeasures(String safetyMeasures) {
        this.safetyMeasures = safetyMeasures;
    }

    public Boolean getHasTransport() {
        return hasTransport;
    }

    public void setHasTransport(Boolean hasTransport) {
        this.hasTransport = hasTransport;
    }

    public Boolean getHasMeals() {
        return hasMeals;
    }

    public void setHasMeals(Boolean hasMeals) {
        this.hasMeals = hasMeals;
    }

    public Boolean getHasDayCare() {
        return hasDayCare;
    }

    public void setHasDayCare(Boolean hasDayCare) {
        this.hasDayCare = hasDayCare;
    }

    public String getTeacherStudentRatio() {
        return teacherStudentRatio;
    }

    public void setTeacherStudentRatio(String teacherStudentRatio) {
        this.teacherStudentRatio = teacherStudentRatio;
    }

    public String getAdmissionCriteria() {
        return admissionCriteria;
    }

    public void setAdmissionCriteria(String admissionCriteria) {
        this.admissionCriteria = admissionCriteria;
    }

    public String getSessionTimings() {
        return sessionTimings;
    }

    public void setSessionTimings(String sessionTimings) {
        this.sessionTimings = sessionTimings;
    }

    public String getSpecialPrograms() {
        return specialPrograms;
    }

    public void setSpecialPrograms(String specialPrograms) {
        this.specialPrograms = specialPrograms;
    }
}
