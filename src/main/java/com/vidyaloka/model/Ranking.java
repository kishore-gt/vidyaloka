package com.vidyaloka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "rankings")
public class Ranking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "institution_id", nullable = false)
    private Institution institution;

    @Column(name = "ranking_position", nullable = false)
    private Integer rank;

    @Column(name = "ranking_year", nullable = false)
    private Integer rankingYear;

    @Enumerated(EnumType.STRING)
    private RankingCategory category;

    private String rankingAgency;

    private Double score;

    public enum RankingCategory {
        OVERALL,
        SCHOOL, PRIMARY, SECONDARY, HIGHER_SECONDARY,
        ENGINEERING, MBA, MEDICAL, LAW, DESIGN,
        PHARMACY, ARCHITECTURE, UNIVERSITY, COLLEGE,
        VOCATIONAL, ITI, POLYTECHNIC,
        ARTS, SCIENCE, COMMERCE,
        NURSING, TEACHER_EDUCATION, AGRICULTURE,
        RESEARCH, INNOVATION, PLACEMENTS,
        FACULTY, INFRASTRUCTURE, STUDENT_SATISFACTION
    }

    // Constructors
    public Ranking() {
    }

    public Ranking(Institution institution, Integer rank, Integer rankingYear, RankingCategory category,
            String rankingAgency, Double score) {
        this.institution = institution;
        this.rank = rank;
        this.rankingYear = rankingYear;
        this.category = category;
        this.rankingAgency = rankingAgency;
        this.score = score;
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

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }

    public Integer getRankingYear() {
        return rankingYear;
    }

    public void setRankingYear(Integer rankingYear) {
        this.rankingYear = rankingYear;
    }

    public RankingCategory getCategory() {
        return category;
    }

    public void setCategory(RankingCategory category) {
        this.category = category;
    }

    public String getRankingAgency() {
        return rankingAgency;
    }

    public void setRankingAgency(String rankingAgency) {
        this.rankingAgency = rankingAgency;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }
}
