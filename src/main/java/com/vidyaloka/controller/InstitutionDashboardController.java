package com.vidyaloka.controller;

import com.vidyaloka.model.Institution;
import com.vidyaloka.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.stream.Collectors;

@Controller
@RequestMapping("/institution")
public class InstitutionDashboardController {

        @Autowired
        private InstitutionService institutionService;

        @Autowired
        private CourseService courseService;

        @Autowired
        private ReviewService reviewService;

        @Autowired
        private QuestionService questionService;

        @Autowired
        private UserService userService;

        @Autowired
        private ArticleService articleService;

        @GetMapping("/dashboard")
        public String institutionDashboard(Model model) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                String username = auth != null ? auth.getName() : "Institution";
                model.addAttribute("username", username);

                // Get institution associated with this user
                var userOpt = userService.findByUsername(username);
                if (userOpt.isPresent()) {
                        var institutionOpt = institutionService.getInstitutionByUserId(userOpt.get().getId());

                        if (institutionOpt.isPresent()) {
                                Institution institution = institutionOpt.get();
                                model.addAttribute("institution", institution);

                                // Institution statistics
                                var courses = courseService.getCoursesByInstitution(institution.getId());
                                model.addAttribute("totalCourses", courses.size());

                                var reviews = reviewService.getReviewsByInstitution(institution.getId());
                                model.addAttribute("totalReviews", reviews.size());
                                model.addAttribute("averageRating", reviews.stream()
                                                .mapToDouble(r -> r.getRating() != null ? r.getRating() : 0)
                                                .average()
                                                .orElse(0.0));

                                // Recent reviews
                                model.addAttribute("recentReviews", reviews.stream()
                                                .limit(5)
                                                .collect(Collectors.toList()));

                                // Questions about this institution
                                // In a real app, we would filter questions tagged for this institution
                                var questions = questionService.getAllQuestions().stream()
                                                .limit(5)
                                                .collect(Collectors.toList());
                                model.addAttribute("recentQuestions", questions);
                        }
                }

                return "institution/dashboard";
        }

        @GetMapping("/profile/edit")
        public String editProfile(Model model) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                String username = auth.getName();
                var user = userService.findByUsername(username).orElseThrow();
                var institution = institutionService.getInstitutionByUserId(user.getId()).orElse(new Institution());

                model.addAttribute("institution", institution);
                model.addAttribute("institutionTypes", com.vidyaloka.model.Institution.InstitutionType.values());
                model.addAttribute("institutionCategories",
                                com.vidyaloka.model.Institution.InstitutionCategory.values());
                return "institution/edit-profile";
        }

        @PostMapping("/profile/edit")
        public String updateProfile(@ModelAttribute Institution institution, Model model) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                String username = auth.getName();
                var user = userService.findByUsername(username).orElseThrow();

                // Ensure we are updating the correct institution linked to this user
                var existingInstitutionOpt = institutionService.getInstitutionByUserId(user.getId());
                if (existingInstitutionOpt.isPresent()) {
                        Institution existing = existingInstitutionOpt.get();
                        // Update fields
                        existing.setName(institution.getName());
                        existing.setLocation(institution.getLocation());
                        existing.setContactPerson(institution.getContactPerson());
                        existing.setMobileNumber(institution.getMobileNumber());
                        existing.setDescription(institution.getDescription());
                        existing.setEstablishedYear(institution.getEstablishedYear());
                        existing.setType(institution.getType());
                        existing.setAccreditation(institution.getAccreditation());
                        existing.setApprovedBy(institution.getApprovedBy());
                        existing.setBrochureUrl(institution.getBrochureUrl());
                        existing.setWebsite(institution.getWebsite());

                        // Handle Multiple Types
                        if (institution.getTypes() != null && !institution.getTypes().isEmpty()) {
                                existing.setTypes(institution.getTypes());
                                // Sync primary type (fallback to first one)
                                existing.setType(institution.getTypes().iterator().next());
                        } else if (institution.getType() != null) {
                                // Fallback if only single type sent (shouldn't happen with new UI but good for
                                // safety)
                                existing.setType(institution.getType());
                                existing.setTypes(java.util.Collections.singleton(institution.getType()));
                        }

                        // New Text Fields
                        existing.setAdmissionProcess(institution.getAdmissionProcess());
                        existing.setPlacementsDescription(institution.getPlacementsDescription());
                        existing.setTopRecruiters(institution.getTopRecruiters());
                        existing.setTotalStudents(institution.getTotalStudents());
                        existing.setFacultyCount(institution.getFacultyCount());
                        existing.setRecentToppers(institution.getRecentToppers());
                        existing.setTopRankers(institution.getTopRankers());
                        existing.setBoard(institution.getBoard());
                        existing.setPlacementRate(institution.getPlacementRate());
                        existing.setHighestPackage(institution.getHighestPackage());
                        existing.setAveragePackage(institution.getAveragePackage());
                        existing.setLogoUrl(institution.getLogoUrl());
                        existing.setImageUrl(institution.getImageUrl());
                        existing.setCategories(institution.getCategories());

                        // IMPORTANT: Preserve verification and featured status
                        // Do NOT overwrite with null/false from form if field is missing or unchecked
                        // in form (if checkbox logic differs)
                        // Actually, if we want to allow admins to control this, we should NOT let
                        // institution users edit isVerified/isFeatured
                        // So we just keep the existing values and ignore whatever came from the form
                        // for these fields.
                        existing.setIsVerified(existing.getIsVerified());
                        existing.setIsFeatured(existing.getIsFeatured());

                        // Update Courses
                        if (institution.getCourses() != null && !institution.getCourses().isEmpty()) {
                                for (com.vidyaloka.model.Course incoming : institution.getCourses()) {
                                        if (incoming.getId() != null) {
                                                existing.getCourses().stream()
                                                                .filter(c -> c.getId().equals(incoming.getId()))
                                                                .findFirst()
                                                                .ifPresent(c -> {
                                                                        c.setName(incoming.getName());
                                                                        c.setFees(incoming.getFees());
                                                                        c.setDuration(incoming.getDuration());
                                                                        c.setEligibility(incoming.getEligibility());
                                                                        // Allow editing degree/category if presented,
                                                                        // but user focused on these 4
                                                                });
                                        }
                                }
                        }

                        institutionService.saveInstitution(existing);
                } else {
                        // New Profile? Currently we expect it to exist from registration/seed
                        institution.setUser(user);
                        institutionService.saveInstitution(institution);
                }

                return "redirect:/institution/dashboard?updated=true";
        }

        @GetMapping("/articles/new")
        public String newArticle(Model model) {
                model.addAttribute("article", new com.vidyaloka.model.Article());
                return "institution/add-article";
        }

        @PostMapping("/articles/new")
        public String postArticle(@ModelAttribute com.vidyaloka.model.Article article) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                String username = auth.getName();
                var user = userService.findByUsername(username).orElseThrow();
                var institution = institutionService.getInstitutionByUserId(user.getId()).orElse(null);

                String authorName = institution != null ? institution.getName() : username;

                article.setAuthor(authorName);
                article.setPublishedDate(java.time.LocalDateTime.now());
                article.setIsLive(true); // Auto-publish for now
                // viewCount defaults to 0

                articleService.saveArticle(article);

                return "redirect:/institution/dashboard?articlePosted=true";
        }

        @GetMapping("/courses/new")
        public String addCourse(Model model) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                String username = auth.getName();
                var user = userService.findByUsername(username).orElseThrow();
                var institution = institutionService.getInstitutionByUserId(user.getId())
                                .orElseThrow(() -> new RuntimeException("Institution not found"));

                com.vidyaloka.model.Course course = new com.vidyaloka.model.Course();
                course.setInstitution(institution);
                model.addAttribute("course", course);
                model.addAttribute("categories", com.vidyaloka.model.Course.CourseCategory.values());
                model.addAttribute("degrees", com.vidyaloka.model.Course.DegreeLevel.values());
                model.addAttribute("modes", com.vidyaloka.model.Course.CourseMode.values());

                return "institution/add-course";
        }

        @PostMapping("/courses/new")
        public String saveCourse(@ModelAttribute com.vidyaloka.model.Course course) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                String username = auth.getName();
                var user = userService.findByUsername(username).orElseThrow();
                var institution = institutionService.getInstitutionByUserId(user.getId()).orElseThrow();

                course.setInstitution(institution);
                courseService.saveCourse(course);

                return "redirect:/institution/profile/edit?courseAdded=true";
        }
}
