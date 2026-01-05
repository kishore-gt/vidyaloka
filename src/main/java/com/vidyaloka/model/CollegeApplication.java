package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Model to track student's college applications
 */
@Entity
@Table(name = "college_applications")
public class CollegeApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "institution_id", nullable = false)
    private Institution institution;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @Column(name = "application_status")
    @Enumerated(EnumType.STRING)
    private ApplicationStatus applicationStatus;

    @Column(name = "application_date")
    private LocalDate applicationDate;

    @Column(name = "application_deadline")
    private LocalDate applicationDeadline;

    @Column(name = "application_number")
    private String applicationNumber;

    @Column(name = "entrance_exam_score")
    private Double entranceExamScore;

    @Column(name = "entrance_exam_name")
    private String entranceExamName; // e.g., "JEE Main", "NEET", "CAT"

    @Column(name = "entrance_exam_rank")
    private Integer entranceExamRank;

    @Column(name = "application_fee_paid")
    private Boolean applicationFeePaid = false;

    @Column(name = "application_fee_amount")
    private Double applicationFeeAmount;

    @Column(name = "admission_fee_amount")
    private Double admissionFeeAmount;

    @Column(name = "admission_fee_paid")
    private Boolean admissionFeePaid = false;

    @Column(name = "admission_date")
    private LocalDate admissionDate;

    @Column(name = "admission_status")
    @Enumerated(EnumType.STRING)
    private AdmissionStatus admissionStatus;

    @Column(name = "counseling_round")
    private String counselingRound; // e.g., "Round 1", "JoSAA Round 1"

    @Column(name = "allotted_seat")
    private Boolean allottedSeat = false;

    @Column(name = "seat_accepted")
    private Boolean seatAccepted = false;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes; // Student's personal notes

    @Column(name = "priority")
    private Integer priority; // 1 = High, 2 = Medium, 3 = Low

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum ApplicationStatus {
        DRAFT, SUBMITTED, UNDER_REVIEW, SHORTLISTED, REJECTED, WAITLISTED, ACCEPTED
    }

    public enum AdmissionStatus {
        PENDING, OFFERED, ACCEPTED, REJECTED, WITHDRAWN, DEFERRED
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

    public CollegeApplication() {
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

    public Institution getInstitution() {
        return institution;
    }

    public void setInstitution(Institution institution) {
        this.institution = institution;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public ApplicationStatus getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(ApplicationStatus applicationStatus) {
        this.applicationStatus = applicationStatus;
    }

    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    public LocalDate getApplicationDeadline() {
        return applicationDeadline;
    }

    public void setApplicationDeadline(LocalDate applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public String getApplicationNumber() {
        return applicationNumber;
    }

    public void setApplicationNumber(String applicationNumber) {
        this.applicationNumber = applicationNumber;
    }

    public Double getEntranceExamScore() {
        return entranceExamScore;
    }

    public void setEntranceExamScore(Double entranceExamScore) {
        this.entranceExamScore = entranceExamScore;
    }

    public String getEntranceExamName() {
        return entranceExamName;
    }

    public void setEntranceExamName(String entranceExamName) {
        this.entranceExamName = entranceExamName;
    }

    public Integer getEntranceExamRank() {
        return entranceExamRank;
    }

    public void setEntranceExamRank(Integer entranceExamRank) {
        this.entranceExamRank = entranceExamRank;
    }

    public Boolean getApplicationFeePaid() {
        return applicationFeePaid;
    }

    public void setApplicationFeePaid(Boolean applicationFeePaid) {
        this.applicationFeePaid = applicationFeePaid;
    }

    public Double getApplicationFeeAmount() {
        return applicationFeeAmount;
    }

    public void setApplicationFeeAmount(Double applicationFeeAmount) {
        this.applicationFeeAmount = applicationFeeAmount;
    }

    public Double getAdmissionFeeAmount() {
        return admissionFeeAmount;
    }

    public void setAdmissionFeeAmount(Double admissionFeeAmount) {
        this.admissionFeeAmount = admissionFeeAmount;
    }

    public Boolean getAdmissionFeePaid() {
        return admissionFeePaid;
    }

    public void setAdmissionFeePaid(Boolean admissionFeePaid) {
        this.admissionFeePaid = admissionFeePaid;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public AdmissionStatus getAdmissionStatus() {
        return admissionStatus;
    }

    public void setAdmissionStatus(AdmissionStatus admissionStatus) {
        this.admissionStatus = admissionStatus;
    }

    public String getCounselingRound() {
        return counselingRound;
    }

    public void setCounselingRound(String counselingRound) {
        this.counselingRound = counselingRound;
    }

    public Boolean getAllottedSeat() {
        return allottedSeat;
    }

    public void setAllottedSeat(Boolean allottedSeat) {
        this.allottedSeat = allottedSeat;
    }

    public Boolean getSeatAccepted() {
        return seatAccepted;
    }

    public void setSeatAccepted(Boolean seatAccepted) {
        this.seatAccepted = seatAccepted;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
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

