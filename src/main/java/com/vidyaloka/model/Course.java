package com.vidyaloka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String duration;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Double fees;

    @Column(columnDefinition = "TEXT")
    private String eligibility;

    @ManyToOne
    @JoinColumn(name = "institution_id", nullable = false)
    private Institution institution;

    @Enumerated(EnumType.STRING)
    private CourseCategory category;

    @Enumerated(EnumType.STRING)
    private DegreeLevel degree;

    @Enumerated(EnumType.STRING)
    private CourseMode mode;

    private Integer seats;

    @Column(columnDefinition = "TEXT")
    private String admissionProcess;

    private String specializations;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private java.util.List<Enrollment> enrollments;

    public enum CourseCategory {
        NURSERY, PRE_PRIMARY, PRIMARY, SECONDARY, HIGHER_SECONDARY,
        ENGINEERING, MEDICAL, MBA, LAW, DESIGN, PHARMACY, ARCHITECTURE,
        ARTS, SCIENCE, COMMERCE, VOCATIONAL, SKILL_DEVELOPMENT,
        DIPLOMA, CERTIFICATION, PROFESSIONAL, TEACHER_TRAINING,
        AVIATION, HOTEL_MANAGEMENT, FASHION, FINE_ARTS, MUSIC,
        DANCE, SPORTS, FILM_TV, JOURNALISM, MASS_COMMUNICATION,
        COMPUTER_SCIENCE, INFORMATION_TECHNOLOGY, DATA_SCIENCE,
        CYBER_SECURITY, ARTIFICIAL_INTELLIGENCE, BUSINESS_STUDIES,
        ACCOUNTING, FINANCE, ECONOMICS, POLITICAL_SCIENCE,
        PSYCHOLOGY, SOCIOLOGY, HISTORY, GEOGRAPHY, LANGUAGES,
        NURSING, PHYSIOTHERAPY, AYUSH, VETERINARY, AGRICULTURE,
        FISHERIES, FORESTRY, MARINE_SCIENCE, ENVIRONMENTAL_SCIENCE
    }

    public enum DegreeLevel {
        NURSERY, PRE_PRIMARY, PRIMARY, UPPER_PRIMARY,
        SECONDARY, HIGHER_SECONDARY,
        UG, PG, DOCTORATE,
        DIPLOMA, ADVANCED_DIPLOMA, PG_DIPLOMA,
        CERTIFICATE, ADVANCED_CERTIFICATE,
        VOCATIONAL, ITI_COURSE, APPRENTICESHIP,
        FOUNDATION, BRIDGE_COURSE, PROFESSIONAL
    }

    public enum CourseMode {
        FULL_TIME, PART_TIME, ONLINE, DISTANCE
    }

    public Course() {
    }

    public Course(Long id, String name, String duration, String description, Double fees, String eligibility,
            Institution institution,
            CourseCategory category, DegreeLevel degree, CourseMode mode) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.description = description;
        this.fees = fees;
        this.eligibility = eligibility;
        this.institution = institution;
        this.category = category;
        this.degree = degree;
        this.mode = mode;
    }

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

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getFees() {
        return fees;
    }

    public void setFees(Double fees) {
        this.fees = fees;
    }

    public String getEligibility() {
        return eligibility;
    }

    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }

    public Institution getInstitution() {
        return institution;
    }

    public void setInstitution(Institution institution) {
        this.institution = institution;
    }

    public CourseCategory getCategory() {
        return category;
    }

    public void setCategory(CourseCategory category) {
        this.category = category;
    }

    public DegreeLevel getDegree() {
        return degree;
    }

    public void setDegree(DegreeLevel degree) {
        this.degree = degree;
    }

    public CourseMode getMode() {
        return mode;
    }

    public void setMode(CourseMode mode) {
        this.mode = mode;
    }

    public Integer getSeats() {
        return seats;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public String getAdmissionProcess() {
        return admissionProcess;
    }

    public void setAdmissionProcess(String admissionProcess) {
        this.admissionProcess = admissionProcess;
    }

    public String getSpecializations() {
        return specializations;
    }

    public void setSpecializations(String specializations) {
        this.specializations = specializations;
    }

    public java.util.List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(java.util.List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}
