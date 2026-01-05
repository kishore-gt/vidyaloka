package com.vidyaloka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "schools")
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "institution_id", nullable = false)
    private Institution institution;

    private Integer class10PerfectScorers; // No. of 10/10 GPA

    private String class10TopScore; // Out of marks, e.g. "598/600"

    private Integer studentsSelectedInEamcet;

    private Integer studentsSelectedInJeeMains;

    private Integer studentsSelectedInNeet;

    // Additional school-specific fields can go here (e.g., board affiliation if
    // different from simple string)

    public School() {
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

    public Integer getClass10PerfectScorers() {
        return class10PerfectScorers;
    }

    public void setClass10PerfectScorers(Integer class10PerfectScorers) {
        this.class10PerfectScorers = class10PerfectScorers;
    }

    public String getClass10TopScore() {
        return class10TopScore;
    }

    public void setClass10TopScore(String class10TopScore) {
        this.class10TopScore = class10TopScore;
    }

    public Integer getStudentsSelectedInEamcet() {
        return studentsSelectedInEamcet;
    }

    public void setStudentsSelectedInEamcet(Integer studentsSelectedInEamcet) {
        this.studentsSelectedInEamcet = studentsSelectedInEamcet;
    }

    public Integer getStudentsSelectedInJeeMains() {
        return studentsSelectedInJeeMains;
    }

    public void setStudentsSelectedInJeeMains(Integer studentsSelectedInJeeMains) {
        this.studentsSelectedInJeeMains = studentsSelectedInJeeMains;
    }

    public Integer getStudentsSelectedInNeet() {
        return studentsSelectedInNeet;
    }

    public void setStudentsSelectedInNeet(Integer studentsSelectedInNeet) {
        this.studentsSelectedInNeet = studentsSelectedInNeet;
    }
}
