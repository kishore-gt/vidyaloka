package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "scholarships")
public class Scholarship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Double amount;

    @Column(columnDefinition = "TEXT")
    private String eligibility;

    private LocalDate applicationDeadline;

    private String provider;

    private String applicationUrl;

    @Enumerated(EnumType.STRING)
    private ScholarshipType type;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "institution_id")
    private Institution institution;

    public enum ScholarshipType {
        MERIT_BASED, NEED_BASED, SPORTS, MINORITY, GIRL_CHILD, GENERAL
    }

    // Constructors
    public Scholarship() {
    }

    public Scholarship(String name, String description, Double amount, String eligibility,
            LocalDate applicationDeadline, String provider, String applicationUrl, ScholarshipType type) {
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.eligibility = eligibility;
        this.applicationDeadline = applicationDeadline;
        this.provider = provider;
        this.applicationUrl = applicationUrl;
        this.type = type;
    }

    public Scholarship(String name, String description, Double amount, String eligibility,
            LocalDate applicationDeadline, String provider, String applicationUrl, ScholarshipType type,
            Institution institution) {
        this(name, description, amount, eligibility, applicationDeadline, provider, applicationUrl, type);
        this.institution = institution;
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

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getEligibility() {
        return eligibility;
    }

    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }

    public LocalDate getApplicationDeadline() {
        return applicationDeadline;
    }

    public void setApplicationDeadline(LocalDate applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getApplicationUrl() {
        return applicationUrl;
    }

    public void setApplicationUrl(String applicationUrl) {
        this.applicationUrl = applicationUrl;
    }

    public ScholarshipType getType() {
        return type;
    }

    public void setType(ScholarshipType type) {
        this.type = type;
    }

    public Institution getInstitution() {
        return institution;
    }

    public void setInstitution(Institution institution) {
        this.institution = institution;
    }
}
