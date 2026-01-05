package com.vidyaloka.service;

import com.vidyaloka.model.Institution;
import com.vidyaloka.model.StudentProfile;
import com.vidyaloka.model.Course;
import com.vidyaloka.model.Course.CourseCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CollegeRecommendationService {

    @Autowired
    private InstitutionService institutionService;

    public List<Institution> getRecommendedColleges(StudentProfile profile) {
        List<Institution> allInstitutions = institutionService.getAllInstitutions();
        
        if (profile == null || profile.getInterestedField() == null) {
            // Return top rated institutions if no profile
            return allInstitutions.stream()
                    .sorted((a, b) -> Double.compare(
                            (b.getRating() != null ? b.getRating() : 0.0),
                            (a.getRating() != null ? a.getRating() : 0.0)))
                    .limit(10)
                    .collect(Collectors.toList());
        }

        // AI-based recommendation algorithm
        Map<Institution, Double> scores = new HashMap<>();

        for (Institution institution : allInstitutions) {
            double score = 0.0;

            // Match by interested field (40% weight)
            score += calculateFieldMatchScore(profile, institution) * 0.4;

            // Match by qualification percentage/rating (20% weight)
            score += calculateRatingScore(profile, institution) * 0.2;

            // Match by location preference (15% weight)
            score += calculateLocationScore(profile, institution) * 0.15;

            // Match by budget (15% weight)
            score += calculateBudgetScore(profile, institution) * 0.15;

            // Match by exam scores/accepted exams (10% weight)
            score += calculateExamMatchScore(profile, institution) * 0.1;

            scores.put(institution, score);
        }

        // Sort by score and return top recommendations
        return scores.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .filter(entry -> entry.getValue() > 0.1) // Only institutions with score > 0.1
                .map(Map.Entry::getKey)
                .limit(15) // Top 15 recommendations
                .collect(Collectors.toList());
    }

    private double calculateFieldMatchScore(StudentProfile profile, Institution institution) {
        String interestedField = profile.getInterestedField();
        if (interestedField == null || interestedField.isEmpty()) {
            return 0.5; // Neutral score
        }

        String fieldLower = interestedField.toLowerCase();
        double score = 0.0;

        // Check institution name
        if (institution.getName() != null && institution.getName().toLowerCase().contains(fieldLower)) {
            score += 0.3;
        }

        // Check courses offered
        if (institution.getCourses() != null) {
            for (Course course : institution.getCourses()) {
                if (course.getCategory() != null) {
                    CourseCategory category = course.getCategory();
                    String categoryName = category.name().toLowerCase();

                    if (fieldLower.contains("engineering") && categoryName.contains("engineering")) {
                        score += 0.4;
                    } else if (fieldLower.contains("medical") && categoryName.contains("medical")) {
                        score += 0.4;
                    } else if (fieldLower.contains("mba") && categoryName.contains("mba")) {
                        score += 0.4;
                    } else if (fieldLower.contains("design") && categoryName.contains("design")) {
                        score += 0.4;
                    } else if (fieldLower.contains("arts") && categoryName.contains("arts")) {
                        score += 0.4;
                    }
                }

                // Check course name
                if (course.getName() != null && course.getName().toLowerCase().contains(fieldLower)) {
                    score += 0.3;
                }
            }
        }

        // Check stream
        if (profile.getStreamOrField() != null) {
            String stream = profile.getStreamOrField().toLowerCase();
            if (institution.getDescription() != null && institution.getDescription().toLowerCase().contains(stream)) {
                score += 0.2;
            }
        }

        return Math.min(score, 1.0); // Cap at 1.0
    }

    private double calculateRatingScore(StudentProfile profile, Institution institution) {
        double score = 0.5; // Base score

        if (institution.getRating() != null) {
            // Higher rating = higher score
            score = institution.getRating() / 5.0; // Normalize to 0-1
        }

        // Boost score if student's percentage is high and institution rating is high
        if (profile.getQualificationPercentage() != null && profile.getQualificationPercentage() >= 80) {
            if (institution.getRating() != null && institution.getRating() >= 4.0) {
                score += 0.2;
            }
        }

        return Math.min(score, 1.0);
    }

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

        if (locationLower.contains(preferredLower) || preferredLower.contains(locationLower)) {
            return 1.0;
        }

        // Partial match (same state)
        String[] preferredParts = preferredLower.split("[,\\s]+");
        for (String part : preferredParts) {
            if (locationLower.contains(part) && part.length() > 3) {
                return 0.7;
            }
        }

        return 0.3; // Low score for different location
    }

    private double calculateBudgetScore(StudentProfile profile, Institution institution) {
        String budgetRange = profile.getBudgetRange();
        if (budgetRange == null || budgetRange.isEmpty() || "any".equalsIgnoreCase(budgetRange)) {
            return 0.5; // Neutral score
        }

        // Parse budget range (e.g., "500000-1000000" or "Below 500000")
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

        // Get average course fee from institution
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
            return 0.5; // Neutral if no fee data
        }

        // Check if fee is within budget
        if (avgFee >= minBudget && avgFee <= maxBudget) {
            return 1.0; // Perfect match
        } else if (avgFee <= maxBudget * 1.2) {
            return 0.7; // Slightly over budget
        } else if (avgFee <= maxBudget * 1.5) {
            return 0.4; // Over budget
        } else {
            return 0.1; // Way over budget
        }
    }

    private double calculateExamMatchScore(StudentProfile profile, Institution institution) {
        String examScores = profile.getExamScores();
        if (examScores == null || examScores.isEmpty()) {
            return 0.5; // Neutral score
        }

        if (institution.getAcceptedExams() == null || institution.getAcceptedExams().isEmpty()) {
            return 0.3;
        }

        // Simple matching - check if student mentioned exams that institution accepts
        String examScoresLower = examScores.toLowerCase();
        double matchCount = 0;
        double totalExams = institution.getAcceptedExams().size();

        for (var exam : institution.getAcceptedExams()) {
            if (exam.getName() != null && examScoresLower.contains(exam.getName().toLowerCase())) {
                matchCount++;
            }
        }

        if (totalExams == 0) {
            return 0.3;
        }

        return matchCount / totalExams;
    }
}
