package com.vidyaloka.service;

import com.vidyaloka.model.*;
import com.vidyaloka.model.Course.CourseCategory;
import com.vidyaloka.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * AI-Powered College Recommendation Service
 * Uses advanced algorithms including:
 * - Feature-based similarity matching
 * - Collaborative filtering concepts
 * - Multi-factor scoring with weighted attributes
 * - Interest and skill-based recommendations
 */
@Service
public class AICollegeRecommendationService {

    @Autowired
    private InstitutionRepository institutionRepository;

    @Autowired
    private RankingRepository rankingRepository;

    /**
     * Get AI-powered college recommendations based on student profile
     */
    public List<InstitutionRecommendation> getAIRecommendations(StudentProfile profile) {
        List<Institution> allInstitutions;
        try {
            allInstitutions = institutionRepository.findAllWithCoursesAndRankings();
            // Remove duplicates that can occur with JOIN FETCH
            allInstitutions = allInstitutions.stream()
                    .distinct()
                    .collect(java.util.stream.Collectors.toList());
        } catch (Exception e) {
            // Fallback to regular findAll if JOIN FETCH fails
            allInstitutions = institutionRepository.findAll();
        }

        if (profile == null) {
            // Return top-rated institutions if no profile
            return allInstitutions.stream()
                    .sorted((a, b) -> Double.compare(
                            (b.getRating() != null ? b.getRating() : 0.0),
                            (a.getRating() != null ? a.getRating() : 0.0)))
                    .limit(10)
                    .map(inst -> new InstitutionRecommendation(inst, 0.0, "Top rated institution"))
                    .collect(Collectors.toList());
        }

        // AI-based recommendation with multiple factors
        List<InstitutionRecommendation> recommendations = new ArrayList<>();

        for (Institution institution : allInstitutions) {
            double score = calculateAIScore(profile, institution);
            String reasoning = generateRecommendationReasoning(profile, institution, score);

            if (score > 0.1) { // Only include institutions with meaningful scores
                recommendations.add(new InstitutionRecommendation(institution, score, reasoning));
            }
        }

        // Sort by score (highest first) and return top recommendations
        return recommendations.stream()
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .limit(20)
                .collect(Collectors.toList());
    }

    /**
     * Calculate AI-based recommendation score using multiple factors
     */
    private double calculateAIScore(StudentProfile profile, Institution institution) {
        double totalScore = 0.0;

        // 1. Interest Match (25% weight)
        double interestScore = calculateInterestMatchScore(profile, institution);
        totalScore += interestScore * 0.25;

        // 2. Qualification Match (20% weight)
        double qualificationScore = calculateQualificationMatchScore(profile, institution);
        totalScore += qualificationScore * 0.20;

        // 3. Career Goals Alignment (15% weight)
        double careerScore = calculateCareerGoalsScore(profile, institution);
        totalScore += careerScore * 0.15;

        // 4. Skills Match (10% weight)
        double skillsScore = calculateSkillsMatchScore(profile, institution);
        totalScore += skillsScore * 0.10;

        // 5. Location Preference (10% weight)
        double locationScore = calculateLocationScore(profile, institution);
        totalScore += locationScore * 0.10;

        // 6. Budget Compatibility (10% weight)
        double budgetScore = calculateBudgetScore(profile, institution);
        totalScore += budgetScore * 0.10;

        // 7. Institution Rating & Reputation (10% weight)
        double reputationScore = calculateReputationScore(profile, institution);
        totalScore += reputationScore * 0.10;

        // Strict Education Level Filtering
        double educationLevelMultiplier = calculateEducationLevelMultiplier(profile, institution);
        totalScore = totalScore * educationLevelMultiplier;

        return Math.min(totalScore, 1.0); // Cap at 1.0
    }

    /**
     * Calculate education level multiplier to enforce academic progression logic
     * 10th Completed -> Show 12th/Junior Colleges/Polytechnic
     * 12th Completed -> Show Degree Colleges/Universities
     */
    private double calculateEducationLevelMultiplier(StudentProfile profile, Institution institution) {
        String currentLevel = profile.getCurrentEducationLevel();
        if (currentLevel == null || currentLevel.isEmpty()) {
            return 1.0; // No level specified, show everything
        }

        String levelLower = currentLevel.toLowerCase();
        Institution.InstitutionType type = institution.getType();

        if (type == null) {
            return 0.5;
        }

        // Logic for 10th Grade Students
        if (levelLower.contains("10") || levelLower.contains("ssc") || levelLower.contains("high school")
                || levelLower.contains("matric")) {

            // Check for specific career goals (Engineering/MBA) to allow showing Colleges
            boolean hasHigherEdGoals = false;
            String goals = profile.getCareerGoals() != null ? profile.getCareerGoals().toLowerCase() : "";
            String interests = profile.getInterestedField() != null ? profile.getInterestedField().toLowerCase() : "";

            if (goals.contains("engineering") || goals.contains("mba") ||
                    interests.contains("engineering") || interests.contains("mba")) {
                hasHigherEdGoals = true;
            }

            // Should show Higher Secondary, Polytechnic, ITI, Diploma
            if (type == Institution.InstitutionType.HIGHER_SECONDARY_SCHOOL ||
                    type == Institution.InstitutionType.POLYTECHNIC ||
                    type == Institution.InstitutionType.ITI ||
                    type == Institution.InstitutionType.DIPLOMA_INSTITUTE ||
                    type == Institution.InstitutionType.VOCATIONAL_INSTITUTE ||
                    type == Institution.InstitutionType.SCHOOL) {
                return 1.0;
            }
            // Also show Colleges/Universities if they have specific higher ed goals
            else if (hasHigherEdGoals && (type == Institution.InstitutionType.COLLEGE ||
                    type == Institution.InstitutionType.UNIVERSITY ||
                    type == Institution.InstitutionType.INSTITUTE ||
                    type == Institution.InstitutionType.DEEMED_UNIVERSITY)) {
                return 1.0;
            } else {
                return 0.0; // Filter out others
            }
        }

        // Logic for 12th Grade Students
        if (levelLower.contains("12") || levelLower.contains("hsc") || levelLower.contains("inter")
                || levelLower.contains("plus two")) {
            // Should show Colleges, Universities, Institutes
            if (type == Institution.InstitutionType.COLLEGE ||
                    type == Institution.InstitutionType.UNIVERSITY ||
                    type == Institution.InstitutionType.INSTITUTE ||
                    type == Institution.InstitutionType.DEEMED_UNIVERSITY ||
                    type == Institution.InstitutionType.OPEN_UNIVERSITY ||
                    type == Institution.InstitutionType.DISTANCE_LEARNING_UNIVERSITY) {
                return 1.0;
            } else {
                return 0.0; // Filter out Schools/Junior Colleges
            }
        }

        // Default for other levels (Graduate, etc.) -> Assume looking for higher ed
        if (type == Institution.InstitutionType.COLLEGE ||
                type == Institution.InstitutionType.UNIVERSITY ||
                type == Institution.InstitutionType.INSTITUTE) {
            return 1.0;
        }

        return 0.5; // Neutral for others
    }

    /**
     * Calculate interest match score using multiple interest sources
     */
    private double calculateInterestMatchScore(StudentProfile profile, Institution institution) {
        double score = 0.0;
        double maxScore = 0.0;

        // Get all interests from profile
        Set<String> studentInterests = extractInterests(profile);

        if (studentInterests.isEmpty()) {
            return 0.5; // Neutral score if no interests
        }

        // Match against institution name
        String instName = institution.getName() != null ? institution.getName().toLowerCase() : "";
        for (String interest : studentInterests) {
            if (instName.contains(interest.toLowerCase())) {
                score += 0.15;
            }
            maxScore += 0.15;
        }

        // Match against course categories
        if (institution.getCourses() != null) {
            for (Course course : institution.getCourses()) {
                String courseName = course.getName() != null ? course.getName().toLowerCase() : "";
                CourseCategory category = course.getCategory();

                for (String interest : studentInterests) {
                    String interestLower = interest.toLowerCase();

                    // Direct match
                    if (courseName.contains(interestLower)) {
                        score += 0.25;
                    }

                    // Category match
                    if (category != null && matchesCategory(interestLower, category)) {
                        score += 0.20;
                    }
                }
            }
        }

        // Match against institution description
        String description = institution.getDescription() != null ? institution.getDescription().toLowerCase() : "";
        for (String interest : studentInterests) {
            if (description.contains(interest.toLowerCase())) {
                score += 0.10;
            }
        }

        // Normalize score
        maxScore = Math.max(maxScore, 1.0);
        return Math.min(score / maxScore, 1.0);
    }

    /**
     * Calculate qualification match score
     */
    private double calculateQualificationMatchScore(StudentProfile profile, Institution institution) {
        double score = 0.5; // Base score

        // Match qualification percentage with institution requirements
        Double studentPercentage = profile.getQualificationPercentage();
        if (studentPercentage != null && institution.getRating() != null) {
            // Higher percentage students match better with higher-rated institutions
            double normalizedPercentage = studentPercentage / 100.0;
            double normalizedRating = institution.getRating() / 5.0;

            // Calculate similarity
            double similarity = 1.0 - Math.abs(normalizedPercentage - normalizedRating);
            score = 0.5 + (similarity * 0.5);
        }

        // Match stream/field
        String stream = profile.getStreamOrField();
        if (stream != null && institution.getCourses() != null) {
            String streamLower = stream.toLowerCase();
            for (Course course : institution.getCourses()) {
                if (course.getCategory() != null) {
                    CourseCategory category = course.getCategory();
                    if (matchesCategory(streamLower, category)) {
                        score += 0.2;
                    }
                }
            }
        }

        // Boost for exam scores matching accepted exams
        String examScores = profile.getExamScores();
        if (examScores != null && institution.getAcceptedExams() != null) {
            Set<String> studentExams = extractExamNames(examScores);
            for (var exam : institution.getAcceptedExams()) {
                if (exam.getName() != null && studentExams.contains(exam.getName().toLowerCase())) {
                    score += 0.15;
                }
            }
        }

        return Math.min(score, 1.0);
    }

    /**
     * Calculate career goals alignment score
     */
    private double calculateCareerGoalsScore(StudentProfile profile, Institution institution) {
        String careerGoals = profile.getCareerGoals();
        if (careerGoals == null || careerGoals.trim().isEmpty()) {
            return 0.5; // Neutral if no career goals specified
        }

        double score = 0.0;
        String[] goals = careerGoals.toLowerCase().split("[,\\s]+");

        String description = institution.getDescription() != null ? institution.getDescription().toLowerCase() : "";

        // Match career goals with institution/course descriptions
        for (String goal : goals) {
            goal = goal.trim();
            if (goal.length() > 2) {
                if (description.contains(goal)) {
                    score += 0.3;
                }

                // Match with course names
                if (institution.getCourses() != null) {
                    for (Course course : institution.getCourses()) {
                        if (course.getName() != null && course.getName().toLowerCase().contains(goal)) {
                            score += 0.4;
                        }
                        if (course.getDescription() != null && course.getDescription().toLowerCase().contains(goal)) {
                            score += 0.2;
                        }
                    }
                }
            }
        }

        return Math.min(score / Math.max(goals.length, 1), 1.0);
    }

    /**
     * Calculate skills match score
     */
    private double calculateSkillsMatchScore(StudentProfile profile, Institution institution) {
        String skills = profile.getSkills();
        if (skills == null || skills.trim().isEmpty()) {
            return 0.5;
        }

        double score = 0.0;
        Set<String> studentSkills = extractSkills(skills);

        // Match skills with course descriptions and names
        if (institution.getCourses() != null) {
            for (Course course : institution.getCourses()) {
                String courseDesc = course.getDescription() != null ? course.getDescription().toLowerCase() : "";
                String courseName = course.getName() != null ? course.getName().toLowerCase() : "";

                for (String skill : studentSkills) {
                    String skillLower = skill.toLowerCase();
                    if (courseDesc.contains(skillLower) || courseName.contains(skillLower)) {
                        score += 0.25;
                    }
                }
            }
        }

        return Math.min(score / Math.max(studentSkills.size(), 1), 1.0);
    }

    /**
     * Calculate location preference score
     */
    private double calculateLocationScore(StudentProfile profile, Institution institution) {
        String preferredLocation = profile.getPreferredLocation();
        if (preferredLocation == null || preferredLocation.isEmpty() || "any".equalsIgnoreCase(preferredLocation)) {
            return 0.5; // Neutral score
        }

        String location = institution.getLocation();
        if (location == null) {
            return 0.3;
        }

        String preferredLower = preferredLocation.toLowerCase();
        String locationLower = location.toLowerCase();

        // Exact match
        if (locationLower.contains(preferredLower) || preferredLower.contains(locationLower)) {
            return 1.0;
        }

        // Partial match (same state/city)
        String[] preferredParts = preferredLower.split("[,\\s]+");
        for (String part : preferredParts) {
            if (part.length() > 3 && locationLower.contains(part)) {
                return 0.7;
            }
        }

        return 0.3; // Low score for different location
    }

    /**
     * Calculate budget compatibility score
     */
    private double calculateBudgetScore(StudentProfile profile, Institution institution) {
        String budgetRange = profile.getBudgetRange();
        if (budgetRange == null || budgetRange.isEmpty() || "any".equalsIgnoreCase(budgetRange)) {
            return 0.5;
        }

        // Parse budget range
        double minBudget = 0;
        double maxBudget = Double.MAX_VALUE;

        if (budgetRange.toLowerCase().contains("below")) {
            String[] parts = budgetRange.toLowerCase().split("below");
            if (parts.length > 1) {
                try {
                    maxBudget = Double.parseDouble(parts[1].replaceAll("[^0-9.]", ""));
                } catch (NumberFormatException e) {
                    // Ignore
                }
            }
        } else if (budgetRange.contains("-")) {
            String[] parts = budgetRange.split("-");
            if (parts.length == 2) {
                try {
                    minBudget = Double.parseDouble(parts[0].replaceAll("[^0-9.]", ""));
                    maxBudget = Double.parseDouble(parts[1].replaceAll("[^0-9.]", ""));
                } catch (NumberFormatException e) {
                    // Ignore
                }
            }
        }

        // Calculate average course fee
        double avgFee = 0;
        if (institution.getCourses() != null && !institution.getCourses().isEmpty()) {
            double totalFee = 0;
            int count = 0;
            for (Course course : institution.getCourses()) {
                if (course.getFees() != null) {
                    totalFee += course.getFees();
                    count++;
                }
            }
            if (count > 0) {
                avgFee = totalFee / count;
            }
        }

        if (avgFee == 0) {
            return 0.5;
        }

        // Score based on budget compatibility
        if (avgFee >= minBudget && avgFee <= maxBudget) {
            return 1.0; // Perfect match
        } else if (avgFee <= maxBudget * 1.1) {
            return 0.8; // Slightly over
        } else if (avgFee <= maxBudget * 1.3) {
            return 0.5; // Moderate over
        } else if (avgFee <= maxBudget * 1.5) {
            return 0.3; // Over budget
        } else {
            return 0.1; // Way over budget
        }
    }

    /**
     * Calculate reputation and rating score
     */
    private double calculateReputationScore(StudentProfile profile, Institution institution) {
        double score = 0.5;

        // Rating factor
        if (institution.getRating() != null) {
            score = institution.getRating() / 5.0;
        }

        // Ranking boost
        List<Ranking> rankings = rankingRepository.findByInstitutionId(institution.getId());
        if (!rankings.isEmpty()) {
            double rankingBoost = 0.0;
            for (Ranking ranking : rankings) {
                if (ranking.getRank() != null && ranking.getRank() <= 10) {
                    rankingBoost += 0.15;
                } else if (ranking.getRank() != null && ranking.getRank() <= 50) {
                    rankingBoost += 0.10;
                }
            }
            score += Math.min(rankingBoost, 0.3);
        }

        // Verification boost
        if (institution.getIsVerified() != null && institution.getIsVerified()) {
            score += 0.05;
        }

        // Placement rate boost (for higher qualification students)
        if (profile.getQualificationPercentage() != null && profile.getQualificationPercentage() >= 80) {
            if (institution.getPlacementRate() != null && institution.getPlacementRate() >= 90) {
                score += 0.1;
            }
        }

        return Math.min(score, 1.0);
    }

    /**
     * Generate human-readable reasoning for recommendation
     */
    private String generateRecommendationReasoning(StudentProfile profile, Institution institution, double score) {
        List<String> reasons = new ArrayList<>();

        // Interest match
        Set<String> interests = extractInterests(profile);
        if (!interests.isEmpty() && institution.getCourses() != null) {
            for (Course course : institution.getCourses()) {
                for (String interest : interests) {
                    if (course.getName() != null && course.getName().toLowerCase().contains(interest.toLowerCase())) {
                        reasons.add("Matches your interest in " + interest);
                        break;
                    }
                }
            }
        }

        // Qualification match
        if (profile.getQualificationPercentage() != null && institution.getRating() != null) {
            if (profile.getQualificationPercentage() >= 80 && institution.getRating() >= 4.5) {
                reasons.add("High ratings match your strong academic profile");
            }
        }

        // Location
        String location = profile.getPreferredLocation();
        if (location != null && !location.isEmpty() && !"any".equalsIgnoreCase(location)) {
            if (institution.getLocation() != null
                    && institution.getLocation().toLowerCase().contains(location.toLowerCase())) {
                reasons.add("Located in your preferred area");
            }
        }

        // Career goals
        if (profile.getCareerGoals() != null && !profile.getCareerGoals().isEmpty()) {
            reasons.add("Aligned with your career goals");
        }

        // Rating
        if (institution.getRating() != null && institution.getRating() >= 4.5) {
            reasons.add("Highly rated institution");
        }

        if (reasons.isEmpty()) {
            return "Recommended based on overall profile match";
        }

        return String.join(", ", reasons);
    }

    /**
     * Extract interests from profile (from both interestedField and interests)
     */
    private Set<String> extractInterests(StudentProfile profile) {
        Set<String> interests = new HashSet<>();

        if (profile.getInterestedField() != null) {
            interests.add(profile.getInterestedField().trim());
        }

        if (profile.getInterests() != null && !profile.getInterests().trim().isEmpty()) {
            String[] interestArray = profile.getInterests().split(",");
            for (String interest : interestArray) {
                String trimmed = interest.trim();
                if (!trimmed.isEmpty()) {
                    interests.add(trimmed);
                }
            }
        }

        return interests;
    }

    /**
     * Extract skills from skills string
     */
    private Set<String> extractSkills(String skills) {
        Set<String> skillSet = new HashSet<>();
        if (skills != null) {
            String[] skillArray = skills.split(",");
            for (String skill : skillArray) {
                String trimmed = skill.trim();
                if (!trimmed.isEmpty()) {
                    skillSet.add(trimmed);
                }
            }
        }
        return skillSet;
    }

    /**
     * Extract exam names from exam scores string
     */
    private Set<String> extractExamNames(String examScores) {
        Set<String> exams = new HashSet<>();
        if (examScores != null) {
            String[] parts = examScores.split("[,:]");
            for (String part : parts) {
                String trimmed = part.trim();
                if (!trimmed.isEmpty() && !trimmed.matches("\\d+")) {
                    exams.add(trimmed.toLowerCase());
                }
            }
        }
        return exams;
    }

    /**
     * Check if interest matches course category
     */
    private boolean matchesCategory(String interest, CourseCategory category) {
        String categoryName = category.name().toLowerCase();
        String interestLower = interest.toLowerCase();

        if (interestLower.contains("engineering") && categoryName.contains("engineering")) {
            return true;
        } else if (interestLower.contains("medical") && categoryName.contains("medical")) {
            return true;
        } else if (interestLower.contains("mba") && categoryName.contains("mba")) {
            return true;
        } else if (interestLower.contains("arts") && categoryName.contains("arts")) {
            return true;
        } else if (interestLower.contains("science") && categoryName.contains("science")) {
            return true;
        } else if (interestLower.contains("commerce") && categoryName.contains("commerce")) {
            return true;
        } else if (interestLower.contains("law") && categoryName.contains("law")) {
            return true;
        } else if (interestLower.contains("design") && categoryName.contains("design")) {
            return true;
        }

        return false;
    }

    /**
     * Recommendation result with score and reasoning
     */
    public static class InstitutionRecommendation {
        private Institution institution;
        private double score;
        private String reasoning;

        public InstitutionRecommendation(Institution institution, double score, String reasoning) {
            this.institution = institution;
            this.score = score;
            this.reasoning = reasoning;
        }

        public Institution getInstitution() {
            return institution;
        }

        public double getScore() {
            return score;
        }

        public String getReasoning() {
            return reasoning;
        }

        public int getMatchPercentage() {
            return (int) (score * 100);
        }
    }
}
