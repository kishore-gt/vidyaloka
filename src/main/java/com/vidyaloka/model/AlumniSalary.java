package com.vidyaloka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alumni_salaries")
public class AlumniSalary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "institution_id", nullable = false)
    private Institution institution;

    private String company;
    private String role;
    private Double salary;
    private Integer experienceYears;
    private String degree;
    private Integer batchYear;

    // Constructors
    public AlumniSalary() {
    }

    public AlumniSalary(Institution institution, String company, String role, 
                       Double salary, Integer experienceYears, String degree, Integer batchYear) {
        this.institution = institution;
        this.company = company;
        this.role = role;
        this.salary = salary;
        this.experienceYears = experienceYears;
        this.degree = degree;
        this.batchYear = batchYear;
    }

    // Getters and Setters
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

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public Integer getBatchYear() {
        return batchYear;
    }

    public void setBatchYear(Integer batchYear) {
        this.batchYear = batchYear;
    }
}

