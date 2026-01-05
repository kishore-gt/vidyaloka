package com.vidyaloka.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * DTO representing an education progression path
 */
public class EducationPath {
    
    private String currentLevel;
    private String currentQualification;
    private List<EducationStep> precedingSteps;
    private List<EducationStep> nextSteps;
    private List<EducationStep> recommendedPath;
    
    public EducationPath() {
        this.precedingSteps = new ArrayList<>();
        this.nextSteps = new ArrayList<>();
        this.recommendedPath = new ArrayList<>();
    }
    
    public static class EducationStep {
        private String level;
        private String qualification;
        private String description;
        private String duration;
        private String eligibility;
        private String exams;
        private List<String> institutions;
        private boolean completed;
        private boolean recommended;
        private String reason;
        
        public EducationStep() {
            this.institutions = new ArrayList<>();
        }
        
        // Getters and Setters
        public String getLevel() {
            return level;
        }
        
        public void setLevel(String level) {
            this.level = level;
        }
        
        public String getQualification() {
            return qualification;
        }
        
        public void setQualification(String qualification) {
            this.qualification = qualification;
        }
        
        public String getDescription() {
            return description;
        }
        
        public void setDescription(String description) {
            this.description = description;
        }
        
        public String getDuration() {
            return duration;
        }
        
        public void setDuration(String duration) {
            this.duration = duration;
        }
        
        public String getEligibility() {
            return eligibility;
        }
        
        public void setEligibility(String eligibility) {
            this.eligibility = eligibility;
        }
        
        public String getExams() {
            return exams;
        }
        
        public void setExams(String exams) {
            this.exams = exams;
        }
        
        public List<String> getInstitutions() {
            return institutions;
        }
        
        public void setInstitutions(List<String> institutions) {
            this.institutions = institutions;
        }
        
        public boolean isCompleted() {
            return completed;
        }
        
        public void setCompleted(boolean completed) {
            this.completed = completed;
        }
        
        public boolean isRecommended() {
            return recommended;
        }
        
        public void setRecommended(boolean recommended) {
            this.recommended = recommended;
        }
        
        public String getReason() {
            return reason;
        }
        
        public void setReason(String reason) {
            this.reason = reason;
        }
    }
    
    // Getters and Setters
    public String getCurrentLevel() {
        return currentLevel;
    }
    
    public void setCurrentLevel(String currentLevel) {
        this.currentLevel = currentLevel;
    }
    
    public String getCurrentQualification() {
        return currentQualification;
    }
    
    public void setCurrentQualification(String currentQualification) {
        this.currentQualification = currentQualification;
    }
    
    public List<EducationStep> getPrecedingSteps() {
        return precedingSteps;
    }
    
    public void setPrecedingSteps(List<EducationStep> precedingSteps) {
        this.precedingSteps = precedingSteps;
    }
    
    public List<EducationStep> getNextSteps() {
        return nextSteps;
    }
    
    public void setNextSteps(List<EducationStep> nextSteps) {
        this.nextSteps = nextSteps;
    }
    
    public List<EducationStep> getRecommendedPath() {
        return recommendedPath;
    }
    
    public void setRecommendedPath(List<EducationStep> recommendedPath) {
        this.recommendedPath = recommendedPath;
    }
}

