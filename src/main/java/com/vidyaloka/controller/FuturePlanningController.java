package com.vidyaloka.controller;

import com.vidyaloka.model.StudentProfile;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.UserRepository;
import com.vidyaloka.service.AIFuturePlanningService;
import com.vidyaloka.service.StudentProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/future-planning")
public class FuturePlanningController {

    @Autowired
    private AIFuturePlanningService futurePlanningService;

    @Autowired
    private StudentProfileService studentProfileService;

    @Autowired
    private UserRepository userRepository;

    /**
     * Display future planning page (Thymeleaf view)
     */
    @GetMapping
    public String showFuturePlanning(
            @RequestParam(value = "userId", required = false) Long userId,
            Authentication authentication,
            Model model) {
        
        try {
            StudentProfile profile = getStudentProfile(userId, authentication);
            
            // Get AI-powered future plan
            AIFuturePlanningService.FuturePlan futurePlan = null;
            try {
                futurePlan = futurePlanningService.getFuturePlan(profile);
            } catch (Exception e) {
                org.slf4j.LoggerFactory.getLogger(FuturePlanningController.class).error("Error getting future plan: {}", e.getMessage(), e);
                futurePlan = null;
            }
            
            model.addAttribute("futurePlan", futurePlan);
            model.addAttribute("hasProfile", profile != null);
            if (profile != null) {
                model.addAttribute("profile", profile);
            }
            
            return "future-planning";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(FuturePlanningController.class).error("Error loading future planning page: {}", e.getMessage(), e);
            model.addAttribute("futurePlan", null);
            model.addAttribute("hasProfile", false);
            return "future-planning";
        }
    }

    /**
     * REST API endpoint to get future plan for current authenticated student
     */
    @GetMapping("/api")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getFuturePlanAPI(Authentication authentication) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            StudentProfile profile = getStudentProfile(null, authentication);
            
            AIFuturePlanningService.FuturePlan futurePlan = 
                    futurePlanningService.getFuturePlan(profile);
            
            response.put("success", true);
            response.put("futurePlan", futurePlan);
            response.put("hasProfile", profile != null);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * REST API endpoint to get future plan by student profile ID
     */
    @GetMapping("/api/{studentId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getFuturePlanByStudentId(@PathVariable Long studentId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<StudentProfile> profileOpt = studentProfileService.getStudentProfileByUserId(studentId);
            
            if (profileOpt.isEmpty()) {
                response.put("success", false);
                response.put("error", "Student profile not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            
            StudentProfile profile = profileOpt.get();
            AIFuturePlanningService.FuturePlan futurePlan = 
                    futurePlanningService.getFuturePlan(profile);
            
            response.put("success", true);
            response.put("futurePlan", futurePlan);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * REST API endpoint to get future plan with custom profile data
     */
    @PostMapping("/api/custom")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getCustomFuturePlan(
            @RequestBody StudentProfile customProfile) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            AIFuturePlanningService.FuturePlan futurePlan = 
                    futurePlanningService.getFuturePlan(customProfile);
            
            response.put("success", true);
            response.put("futurePlan", futurePlan);
            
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
