package com.vidyaloka.controller;

import com.vidyaloka.model.CollegeApplication;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.UserRepository;
import com.vidyaloka.service.CollegeApplicationService;
import com.vidyaloka.service.InstitutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Controller for managing student college applications
 */
@Controller
@RequestMapping("/student/applications")
public class StudentApplicationController {

    @Autowired
    private CollegeApplicationService applicationService;

    @Autowired
    private InstitutionService institutionService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String listApplications(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        Long userId = userOpt.get().getId();
        try {
            var applications = applicationService.getUserApplications(userId);
            var activeApplications = applicationService.getActiveApplications(userId);
            var upcomingDeadlines = applicationService.getUpcomingDeadlines(userId);
            
            model.addAttribute("applications", applications != null ? applications : new java.util.ArrayList<>());
            model.addAttribute("activeApplications", activeApplications != null ? activeApplications : new java.util.ArrayList<>());
            model.addAttribute("upcomingDeadlines", upcomingDeadlines != null ? upcomingDeadlines : new java.util.ArrayList<>());
            model.addAttribute("totalApplications", applications != null ? applications.size() : 0);
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudentApplicationController.class).error("Error loading applications: {}", e.getMessage(), e);
            model.addAttribute("applications", new java.util.ArrayList<>());
            model.addAttribute("activeApplications", new java.util.ArrayList<>());
            model.addAttribute("upcomingDeadlines", new java.util.ArrayList<>());
            model.addAttribute("totalApplications", 0);
        }

        return "student/applications";
    }

    @GetMapping("/new")
    public String showApplicationForm(@RequestParam(required = false) Long institutionId,
                                      @RequestParam(required = false) Long courseId,
                                      Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        try {
            model.addAttribute("application", new CollegeApplication());
            if (institutionId != null) {
                try {
                    var institution = institutionService.getInstitutionById(institutionId);
                    if (institution.isPresent()) {
                        model.addAttribute("selectedInstitution", institution.get());
                    }
                } catch (Exception e) {
                    // Ignore institution fetch errors
                }
            }
            try {
                var institutions = institutionService.getAllInstitutions();
                model.addAttribute("institutions", institutions != null ? institutions : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("institutions", new java.util.ArrayList<>());
            }
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudentApplicationController.class).error("Error loading application form: {}", e.getMessage(), e);
            model.addAttribute("application", new CollegeApplication());
            model.addAttribute("institutions", new java.util.ArrayList<>());
        }

        return "student/application-form";
    }

    @PostMapping
    public String createApplication(@ModelAttribute CollegeApplication application,
                                    @RequestParam(required = false) Long institutionId,
                                    @RequestParam(required = false) Long courseId,
                                    Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            if (institutionId == null) {
                model.addAttribute("error", "Please select an institution");
                model.addAttribute("application", application);
                try {
                    model.addAttribute("institutions", institutionService.getAllInstitutions());
                } catch (Exception ex) {
                    model.addAttribute("institutions", new java.util.ArrayList<>());
                }
                return "student/application-form";
            }
            applicationService.createApplication(userOpt.get().getId(), institutionId, courseId, application);
            return "redirect:/student/applications?success";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudentApplicationController.class).error("Error creating application: {}", e.getMessage(), e);
            model.addAttribute("error", "Failed to create application: " + e.getMessage());
            model.addAttribute("application", application);
            try {
                model.addAttribute("institutions", institutionService.getAllInstitutions());
            } catch (Exception ex) {
                model.addAttribute("institutions", new java.util.ArrayList<>());
            }
            return "student/application-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            var applicationOpt = applicationService.getApplication(id);
            if (applicationOpt.isEmpty() || !applicationOpt.get().getUser().getId().equals(userOpt.get().getId())) {
                return "redirect:/student/applications?error=notfound";
            }

            model.addAttribute("application", applicationOpt.get());
            try {
                var institutions = institutionService.getAllInstitutions();
                model.addAttribute("institutions", institutions != null ? institutions : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("institutions", new java.util.ArrayList<>());
            }
            return "student/application-form";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudentApplicationController.class).error("Error loading application for edit: {}", e.getMessage(), e);
            return "redirect:/student/applications?error=notfound";
        }
    }

    @PostMapping("/{id}")
    public String updateApplication(@PathVariable Long id, @ModelAttribute CollegeApplication application, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            applicationService.updateApplication(id, application);
            return "redirect:/student/applications?success";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudentApplicationController.class).error("Error updating application: {}", e.getMessage(), e);
            model.addAttribute("error", "Failed to update application: " + e.getMessage());
            model.addAttribute("application", application);
            try {
                model.addAttribute("institutions", institutionService.getAllInstitutions());
            } catch (Exception ex) {
                model.addAttribute("institutions", new java.util.ArrayList<>());
            }
            return "student/application-form";
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteApplication(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            var applicationOpt = applicationService.getApplication(id);
            if (applicationOpt.isPresent() && applicationOpt.get().getUser().getId().equals(userOpt.get().getId())) {
                applicationService.deleteApplication(id);
            }
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudentApplicationController.class).error("Error deleting application: {}", e.getMessage(), e);
        }

        return "redirect:/student/applications?deleted";
    }
}

