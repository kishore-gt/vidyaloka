package com.vidyaloka.controller;

import com.vidyaloka.model.Institution.InstitutionType;
import com.vidyaloka.service.InstitutionService;
import com.vidyaloka.service.ExamService;
import com.vidyaloka.service.CourseService;
import com.vidyaloka.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.stream.Collectors;

@Controller
public class HomeController {

        @Autowired
        private InstitutionService institutionService;

        @Autowired
        private ExamService examService;

        @Autowired
        private CourseService courseService;

        @Autowired
        private ArticleService articleService;

        @Autowired
        private com.vidyaloka.service.LiveUpdateService liveUpdateService;

        @GetMapping("/")
        public String home(Model model) {
                try {
                        // Get all institutions and filter featured ones
                        var allInstitutions = institutionService.getAllActiveInstitutions(); // Filtered by Verified & Paid
                        if (allInstitutions == null) {
                                allInstitutions = new java.util.ArrayList<>();
                        }
                        
                        var featuredInstitutions = allInstitutions.stream()
                                        .filter(inst -> inst != null && inst.getIsFeatured() != null && inst.getIsFeatured())
                                        .limit(4)
                                        .collect(Collectors.toList());

                        // If no featured institutions, just take first 4
                        if (featuredInstitutions.isEmpty()) {
                                featuredInstitutions = allInstitutions.stream()
                                                .filter(inst -> inst != null)
                                                .limit(4)
                                                .collect(Collectors.toList());
                        }

                        model.addAttribute("institutions", allInstitutions);
                        model.addAttribute("featuredInstitutions", featuredInstitutions);

                        // Get nursery schools (featured)
                        var nurserySchools = allInstitutions.stream()
                                        .filter(inst -> inst != null && 
                                                       (inst.getType() == InstitutionType.NURSERY_SCHOOL ||
                                                        inst.getType() == InstitutionType.PRE_PRIMARY_SCHOOL ||
                                                        inst.getType() == InstitutionType.PRIMARY_SCHOOL))
                                        .limit(6)
                                        .collect(Collectors.toList());
                        model.addAttribute("nurserySchools", nurserySchools);

                        // Get live updates
                        try {
                                var liveUpdates = liveUpdateService.getLiveUpdates();
                                if (liveUpdates != null) {
                                        model.addAttribute("liveUpdates", liveUpdates.stream()
                                                        .limit(5)
                                                        .collect(Collectors.toList()));
                                } else {
                                        model.addAttribute("liveUpdates", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("liveUpdates", new java.util.ArrayList<>());
                        }

                        // Get featured exams (JEE, UPSC, Govt)
                        try {
                                var featuredExamNames = java.util.Arrays.asList("JEE Main", "UPSC CSE", "SSC CGL", "IBPS PO", "GATE",
                                                "NEET UG");
                                var featuredExams = examService.getFeaturedExams(featuredExamNames);
                                model.addAttribute("featuredExams", featuredExams != null ? featuredExams : new java.util.ArrayList<>());
                        } catch (Exception e) {
                                model.addAttribute("featuredExams", new java.util.ArrayList<>());
                        }

                        // Get upcoming exams (top 30)
                        try {
                                var upcomingExams = examService.getUpcomingExams();
                                if (upcomingExams != null) {
                                        model.addAttribute("upcomingExams", upcomingExams.stream()
                                                        .limit(30)
                                                        .collect(Collectors.toList()));
                                } else {
                                        model.addAttribute("upcomingExams", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("upcomingExams", new java.util.ArrayList<>());
                        }

                        // Get all courses (for trending courses section)
                        try {
                                var allCourses = courseService.getAllCourses();
                                model.addAttribute("courses", allCourses != null ? allCourses : new java.util.ArrayList<>());
                        } catch (Exception e) {
                                model.addAttribute("courses", new java.util.ArrayList<>());
                        }

                        // Get latest articles (top 6)
                        try {
                                var latestArticles = articleService.getLatestArticles();
                                model.addAttribute("latestArticles", latestArticles != null ? latestArticles : new java.util.ArrayList<>());
                        } catch (Exception e) {
                                model.addAttribute("latestArticles", new java.util.ArrayList<>());
                        }

                        return "index";
                } catch (Exception e) {
                        // Log the error and return a safe state
                        org.slf4j.LoggerFactory.getLogger(HomeController.class).error("Error loading homepage: {}", e.getMessage(), e);
                        model.addAttribute("institutions", new java.util.ArrayList<>());
                        model.addAttribute("featuredInstitutions", new java.util.ArrayList<>());
                        model.addAttribute("nurserySchools", new java.util.ArrayList<>());
                        model.addAttribute("liveUpdates", new java.util.ArrayList<>());
                        model.addAttribute("featuredExams", new java.util.ArrayList<>());
                        model.addAttribute("upcomingExams", new java.util.ArrayList<>());
                        model.addAttribute("courses", new java.util.ArrayList<>());
                        model.addAttribute("latestArticles", new java.util.ArrayList<>());
                        return "index";
                }
        }

        @GetMapping("/about")
        public String about() {
                return "about";
        }

        @GetMapping("/contact")
        public String contact() {
                return "contact";
        }

        @GetMapping("/privacy")
        public String privacy() {
                return "privacy";
        }

        @GetMapping("/terms")
        public String terms() {
                return "terms";
        }
}
