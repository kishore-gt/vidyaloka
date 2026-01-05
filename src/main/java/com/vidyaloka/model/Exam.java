package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "exams")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDate examDate;

    private LocalDate registrationStartDate;

    private LocalDate registrationEndDate;

    @Column(columnDefinition = "TEXT")
    private String eligibility;

    @Column(columnDefinition = "TEXT")
    private String syllabus;

    @Column(columnDefinition = "TEXT")
    private String examPattern;

    private String officialWebsite;

    private String conductingBody;

    @Enumerated(EnumType.STRING)
    private ExamLevel examLevel;

    @Enumerated(EnumType.STRING)
    private ExamCategory category;

    @ManyToMany(mappedBy = "acceptedExams")
    private Set<Institution> institutions = new HashSet<>();

    private String imageUrl;

    public enum ExamLevel {
        NATIONAL, STATE, UNIVERSITY, BOARD, SCHOOL, 
        INSTITUTIONAL, INTERNATIONAL
    }

    public enum ExamCategory {
        NURSERY, PRE_PRIMARY, PRIMARY, UPPER_PRIMARY, 
        SECONDARY, HIGHER_SECONDARY, BOARD,
        ENGINEERING, MEDICAL, MBA, LAW, DESIGN, 
        NURSING, TEACHING, VOCATIONAL, SKILL_BASED,
        GENERAL, ENTRANCE, SCHOLARSHIP, COMPETITIVE,
        LANGUAGE, PROFESSIONAL, CERTIFICATION,
        PHARMACY, ARCHITECTURE, AGRICULTURE, 
        ARTS, SCIENCE, COMMERCE, MANAGEMENT,
        COMPUTER_SCIENCE, INFORMATION_TECHNOLOGY,
        AVIATION, HOTEL_MANAGEMENT, FASHION,
        FINE_ARTS, MUSIC, DANCE, SPORTS,
        FILM_TV, JOURNALISM, MASS_COMMUNICATION
    }

    // Constructors
    public Exam() {
    }

    public Exam(String name, String description, LocalDate examDate, LocalDate registrationStartDate,
            LocalDate registrationEndDate, String eligibility, String syllabus, String examPattern,
            String officialWebsite, String conductingBody, ExamLevel examLevel, ExamCategory category) {
        this.name = name;
        this.description = description;
        this.examDate = examDate;
        this.registrationStartDate = registrationStartDate;
        this.registrationEndDate = registrationEndDate;
        this.eligibility = eligibility;
        this.syllabus = syllabus;
        this.examPattern = examPattern;
        this.officialWebsite = officialWebsite;
        this.conductingBody = conductingBody;
        this.examLevel = examLevel;
        this.category = category;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }

    public LocalDate getRegistrationStartDate() {
        return registrationStartDate;
    }

    public void setRegistrationStartDate(LocalDate registrationStartDate) {
        this.registrationStartDate = registrationStartDate;
    }

    public LocalDate getRegistrationEndDate() {
        return registrationEndDate;
    }

    public void setRegistrationEndDate(LocalDate registrationEndDate) {
        this.registrationEndDate = registrationEndDate;
    }

    public String getEligibility() {
        return eligibility;
    }

    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }

    public String getSyllabus() {
        return syllabus;
    }

    public void setSyllabus(String syllabus) {
        this.syllabus = syllabus;
    }

    public String getExamPattern() {
        return examPattern;
    }

    public void setExamPattern(String examPattern) {
        this.examPattern = examPattern;
    }

    public String getOfficialWebsite() {
        return officialWebsite;
    }

    public void setOfficialWebsite(String officialWebsite) {
        this.officialWebsite = officialWebsite;
    }

    public String getConductingBody() {
        return conductingBody;
    }

    public void setConductingBody(String conductingBody) {
        this.conductingBody = conductingBody;
    }

    public ExamLevel getExamLevel() {
        return examLevel;
    }

    public void setExamLevel(ExamLevel examLevel) {
        this.examLevel = examLevel;
    }

    public ExamCategory getCategory() {
        return category;
    }

    public void setCategory(ExamCategory category) {
        this.category = category;
    }

    public Set<Institution> getInstitutions() {
        return institutions;
    }

    public void setInstitutions(Set<Institution> institutions) {
        this.institutions = institutions;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
