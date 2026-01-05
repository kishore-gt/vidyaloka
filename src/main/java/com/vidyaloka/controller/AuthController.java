package com.vidyaloka.controller;

import com.vidyaloka.model.User;
import com.vidyaloka.model.StudentProfile;
import com.vidyaloka.service.UserService;
import com.vidyaloka.service.StudentProfileService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private StudentProfileService studentProfileService;

    @Autowired
    private com.vidyaloka.service.InstitutionService institutionService;

    @GetMapping("/login")
    public String login(Model model) {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("studentProfile", new StudentProfile());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult,
            @RequestParam(value = "currentEducationLevel", required = false) String currentEducationLevel,
            @RequestParam(value = "qualificationPercentage", required = false) String qualificationPercentage,
            @RequestParam(value = "qualificationName", required = false) String qualificationName,
            @RequestParam(value = "boardOrUniversity", required = false) String boardOrUniversity,
            @RequestParam(value = "streamOrField", required = false) String streamOrField,
            @RequestParam(value = "interestedField", required = false) String interestedField,
            @RequestParam(value = "examScores", required = false) String examScores,
            @RequestParam(value = "preferredLocation", required = false) String preferredLocation,
            @RequestParam(value = "budgetRange", required = false) String budgetRange,
            @RequestParam(value = "careerGoals", required = false) String careerGoals,
            @RequestParam(value = "instituteName", required = false) String instituteName,
            @RequestParam(value = "contactPerson", required = false) String contactPerson,
            @RequestParam(value = "mobileNumber", required = false) String mobileNumber,
            @RequestParam(value = "city", required = false) String city,
            @RequestParam(value = "instituteType", required = false) String instituteType,
            @RequestParam(value = "gradeRange", required = false) String gradeRange,
            @RequestParam(value = "showFeesPreference", required = false) Boolean showFeesPreference,
            @RequestParam(value = "showPlacementsPreference", required = false) Boolean showPlacementsPreference,
            Model model) {
        try {
            // Check validation errors
            if (bindingResult.hasErrors()) {
                logger.warn("Validation errors in registration: {}", bindingResult.getAllErrors());
                model.addAttribute("studentProfile", new StudentProfile());
                return "register";
            }

            // Check if username already exists
            if (userService.findByUsername(user.getUsername()).isPresent()) {
                model.addAttribute("error", "Username already exists. Please choose a different username.");
                model.addAttribute("user", user);
                model.addAttribute("studentProfile", new StudentProfile());
                return "register";
            }

            // Check if email already exists
            if (userService.findByEmail(user.getEmail()).isPresent()) {
                model.addAttribute("error", "Email already registered. Please use a different email or login.");
                model.addAttribute("user", user);
                model.addAttribute("studentProfile", new StudentProfile());
                return "register";
            }

            // If role is not set or invalid, default to STUDENT
            if (user.getRole() == null) {
                user.setRole(User.Role.STUDENT);
            }

            // Additional validation for Institution
            if (user.getRole() == User.Role.INSTITUTION) {
                if (instituteName == null || instituteName.trim().isEmpty()) {
                    model.addAttribute("error", "Institute Name is required for Institution registration.");
                    model.addAttribute("user", user);
                    return "register";
                }
            }

            // Safeguard: If instituteName is present, ensure Role is INSTITUTION
            if (instituteName != null && !instituteName.trim().isEmpty()) {
                user.setRole(User.Role.INSTITUTION);
            }

            // Disable Institution users by default (require verification)
            if (user.getRole() == User.Role.INSTITUTION) {
                user.setEnabled(false);
                System.out.println("Disabling new Institution user pending approval: " + user.getUsername());
            }

            System.out.println("Registering user: " + user.getUsername() + ", Role: " + user.getRole());

            // Register the user
            User savedUser = userService.registerUser(user);

            // If student, create student profile
            if (user.getRole() == User.Role.STUDENT &&
                    (currentEducationLevel != null || interestedField != null ||
                            qualificationPercentage != null || streamOrField != null ||
                            (careerGoals != null && !careerGoals.isEmpty()))) {
                System.out.println("Processing Student Profile...");
                StudentProfile profile = new StudentProfile();
                profile.setUser(savedUser);

                if (currentEducationLevel != null && !currentEducationLevel.isEmpty()) {
                    profile.setCurrentEducationLevel(currentEducationLevel);
                }
                if (qualificationPercentage != null && !qualificationPercentage.isEmpty()) {
                    try {
                        profile.setQualificationPercentage(Double.parseDouble(qualificationPercentage));
                    } catch (NumberFormatException e) {
                        // Ignore invalid number
                    }
                }
                if (qualificationName != null && !qualificationName.isEmpty()) {
                    profile.setQualificationName(qualificationName);
                }
                if (boardOrUniversity != null && !boardOrUniversity.isEmpty()) {
                    profile.setBoardOrUniversity(boardOrUniversity);
                }
                if (streamOrField != null && !streamOrField.isEmpty()) {
                    profile.setStreamOrField(streamOrField);
                }
                if (interestedField != null && !interestedField.isEmpty()) {
                    profile.setInterestedField(interestedField);
                }
                if (examScores != null && !examScores.isEmpty()) {
                    profile.setExamScores(examScores);
                }
                if (preferredLocation != null && !preferredLocation.isEmpty()) {
                    profile.setPreferredLocation(preferredLocation);
                }
                if (budgetRange != null && !budgetRange.isEmpty()) {
                    profile.setBudgetRange(budgetRange);
                }
                if (careerGoals != null && !careerGoals.isEmpty()) {
                    profile.setCareerGoals(careerGoals);
                }

                try {
                    studentProfileService.saveStudentProfile(profile);
                } catch (Exception e) {
                    // Rollback user creation if profile fails
                    userService.deleteUser(savedUser.getId());
                    throw new RuntimeException("Failed to save student profile: " + e.getMessage());
                }

                // Redirect to recommendations page for students
                return "redirect:/recommendations?userId=" + savedUser.getId();
            }

            // If Institution, create Institution Profile
            if (user.getRole() == User.Role.INSTITUTION) {
                System.out.println("Processing Institution Profile for user: " + savedUser.getUsername());
                com.vidyaloka.model.Institution institution = new com.vidyaloka.model.Institution();
                institution.setName(instituteName);
                institution.setContactPerson(contactPerson);
                institution.setMobileNumber(mobileNumber);
                institution.setLocation(city); // Storing City as Location for now
                institution.setUser(savedUser);
                institution.setGradeRange(gradeRange);
                institution.setShowFees(showFeesPreference != null ? showFeesPreference : false);
                institution.setShowPlacements(showPlacementsPreference != null ? showPlacementsPreference : false);
                institution.setIsVerified(false); // Default to unverified

                if (instituteType != null && !instituteType.isEmpty()) {
                    try {
                        institution.setType(com.vidyaloka.model.Institution.InstitutionType.valueOf(instituteType));
                    } catch (Exception e) {
                        // Ignore invalid enum
                    }
                }

                try {
                    institutionService.saveInstitution(institution);
                } catch (Exception e) {
                    // Rollback user creation
                    userService.deleteUser(savedUser.getId());
                    throw new RuntimeException("Failed to save institution profile: " + e.getMessage());
                }
                System.out.println("Redirecting to payment page: /payment/" + institution.getId());
                return "redirect:/payment/" + institution.getId();
            }

            return "redirect:/login?registered=true";
        } catch (Exception e) {
            e.printStackTrace(); // Log the error
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            model.addAttribute("user", user);

            // Re-populate dummy profile to avoid nulls in template (though template uses
            // raw names mostly)
            StudentProfile dummyProfile = new StudentProfile();
            dummyProfile.setCareerGoals(careerGoals); // Preserve at least this
            model.addAttribute("studentProfile", dummyProfile);

            return "register";
        }
    }
}
