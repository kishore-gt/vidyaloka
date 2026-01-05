package com.vidyaloka.controller;

import com.vidyaloka.model.StudentProfile;
import com.vidyaloka.model.User;
import com.vidyaloka.service.StudentProfileService;
import com.vidyaloka.service.AICollegeRecommendationService;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/recommendations")
public class RecommendationController {

    @Autowired
    private StudentProfileService studentProfileService;

    @Autowired
    private AICollegeRecommendationService aiRecommendationService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private com.vidyaloka.service.EducationProgressionService educationProgressionService;

    /**
     * Display recommendations page (Thymeleaf view)
     */
    @GetMapping
    public String showRecommendations(
            @RequestParam(value = "userId", required = false) Long userId,
            Authentication authentication,
            Model model) {
        
        try {
            StudentProfile profile = getStudentProfile(userId, authentication);
            
            // Get AI-powered recommendations
            List<AICollegeRecommendationService.InstitutionRecommendation> recommendations = new java.util.ArrayList<>();
            try {
                recommendations = aiRecommendationService.getAIRecommendations(profile);
                if (recommendations == null) {
                    recommendations = new java.util.ArrayList<>();
                }
            } catch (Exception e) {
                org.slf4j.LoggerFactory.getLogger(RecommendationController.class).error("Error getting recommendations: {}", e.getMessage(), e);
                recommendations = new java.util.ArrayList<>();
            }
            
            // Get education progression path
            com.vidyaloka.dto.EducationPath educationPath = null;
            if (profile != null) {
                try {
                    educationPath = educationProgressionService.generateEducationPath(profile);
                } catch (Exception e) {
                    org.slf4j.LoggerFactory.getLogger(RecommendationController.class).error("Error generating education path: {}", e.getMessage(), e);
                    educationPath = null;
                }
            }
            
            model.addAttribute("recommendations", recommendations);
            model.addAttribute("hasProfile", profile != null);
            model.addAttribute("educationPath", educationPath);
            if (profile != null) {
                model.addAttribute("profile", profile);
            }
            
            return "recommendations";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(RecommendationController.class).error("Error loading recommendations page: {}", e.getMessage(), e);
            model.addAttribute("recommendations", new java.util.ArrayList<>());
            model.addAttribute("hasProfile", false);
            model.addAttribute("educationPath", null);
            return "recommendations";
        }
    }

    /**
     * REST API endpoint to get AI recommendations for current authenticated student
     */
    @GetMapping("/api/ai")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getAIRecommendationsAPI(Authentication authentication) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            StudentProfile profile = getStudentProfile(null, authentication);
            
            List<AICollegeRecommendationService.InstitutionRecommendation> recommendations = 
                    aiRecommendationService.getAIRecommendations(profile);
            
            // Get education progression path
            com.vidyaloka.dto.EducationPath educationPath = null;
            if (profile != null) {
                educationPath = educationProgressionService.generateEducationPath(profile);
            }
            
            response.put("success", true);
            response.put("recommendations", recommendations);
            response.put("count", recommendations.size());
            response.put("hasProfile", profile != null);
            response.put("educationPath", educationPath);
            
            if (profile != null) {
                Map<String, Object> profileData = new HashMap<>();
                profileData.put("qualificationPercentage", profile.getQualificationPercentage());
                profileData.put("interestedField", profile.getInterestedField());
                profileData.put("interests", profile.getInterests());
                profileData.put("streamOrField", profile.getStreamOrField());
                profileData.put("currentEducationLevel", profile.getCurrentEducationLevel());
                profileData.put("qualificationName", profile.getQualificationName());
                response.put("profile", profileData);
            }
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * REST API endpoint to get AI recommendations by student profile ID
     */
    @GetMapping("/api/ai/{studentId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getAIRecommendationsByStudentId(@PathVariable Long studentId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<StudentProfile> profileOpt = studentProfileService.getStudentProfileByUserId(studentId);
            
            if (profileOpt.isEmpty()) {
                response.put("success", false);
                response.put("error", "Student profile not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            
            StudentProfile profile = profileOpt.get();
            List<AICollegeRecommendationService.InstitutionRecommendation> recommendations = 
                    aiRecommendationService.getAIRecommendations(profile);
            
            response.put("success", true);
            response.put("recommendations", recommendations);
            response.put("count", recommendations.size());
            response.put("profile", profile);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * REST API endpoint to get personalized recommendations with custom profile data
     */
    @PostMapping("/api/ai/custom")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getCustomAIRecommendations(
            @RequestBody StudentProfile customProfile) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<AICollegeRecommendationService.InstitutionRecommendation> recommendations = 
                    aiRecommendationService.getAIRecommendations(customProfile);
            
            response.put("success", true);
            response.put("recommendations", recommendations);
            response.put("count", recommendations.size());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Helper method to get student profile from userId or authentication
     */
    private StudentProfile getStudentProfile(Long userId, Authentication authentication) {
        StudentProfile profile = null;
        
        // Try to get profile by userId
        if (userId != null) {
            Optional<StudentProfile> profileOpt = studentProfileService.getStudentProfileByUserId(userId);
            if (profileOpt.isPresent()) {
                profile = profileOpt.get();
            }
        }
        
        // If no profile found and user is authenticated, try to get by current user
        if (profile == null && authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            Optional<User> userOpt = userRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                Optional<StudentProfile> profileOpt = studentProfileService.getStudentProfileByUser(userOpt.get());
                if (profileOpt.isPresent()) {
                    profile = profileOpt.get();
                }
            }
        }
        
        return profile;
    }
}
