package com.vidyaloka.model;

import jakarta.persistence.*;

@Entity
@Table(name = "achievements")
public class Achievement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String achievementCode; // e.g., "FIRST_QUIZ", "STREAK_7", "PERFECT_SCORE"

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String iconUrl; // Badge/icon image URL

    private Integer pointsReward;

    @Enumerated(EnumType.STRING)
    private AchievementCategory category;

    @Enumerated(EnumType.STRING)
    private AchievementRarity rarity;

    private String achievementCondition; // Condition to unlock (e.g., "Complete 10 quizzes")

    @OneToMany(mappedBy = "achievement", cascade = CascadeType.ALL)
    private java.util.List<UserAchievement> userAchievements = new java.util.ArrayList<>();

    public enum AchievementCategory {
        QUIZ, STUDY, STREAK, PERFECT_SCORE,
        EXPLORATION, SOCIAL, MILESTONE, SPECIAL
    }

    public enum AchievementRarity {
        COMMON, RARE, EPIC, LEGENDARY
    }

    // Constructors
    public Achievement() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAchievementCode() {
        return achievementCode;
    }

    public void setAchievementCode(String achievementCode) {
        this.achievementCode = achievementCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public Integer getPointsReward() {
        return pointsReward;
    }

    public void setPointsReward(Integer pointsReward) {
        this.pointsReward = pointsReward;
    }

    public AchievementCategory getCategory() {
        return category;
    }

    public void setCategory(AchievementCategory category) {
        this.category = category;
    }

    public AchievementRarity getRarity() {
        return rarity;
    }

    public void setRarity(AchievementRarity rarity) {
        this.rarity = rarity;
    }

    public String getAchievementCondition() {
        return achievementCondition;
    }

    public void setAchievementCondition(String achievementCondition) {
        this.achievementCondition = achievementCondition;
    }

    public java.util.List<UserAchievement> getUserAchievements() {
        return userAchievements;
    }

    public void setUserAchievements(java.util.List<UserAchievement> userAchievements) {
        this.userAchievements = userAchievements;
    }
}
