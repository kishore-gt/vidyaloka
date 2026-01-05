package com.vidyaloka.controller;

import com.vidyaloka.model.User.Role;
import com.vidyaloka.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private UserService userService;

    @Autowired
    private com.vidyaloka.service.InstitutionService institutionService;

    @Autowired
    private com.vidyaloka.service.CourseService courseService;

    @Autowired
    private com.vidyaloka.service.ExamService examService;

    @Autowired
    private com.vidyaloka.service.ArticleService articleService;

    @Autowired
    private com.vidyaloka.service.QuestionService questionService;

    @GetMapping("/dashboard")
    public String dashboard() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !auth.getName().equals("anonymousUser")) {
            var userOpt = userService.findByUsername(auth.getName());
            if (userOpt.isPresent()) {
                Role role = userOpt.get().getRole();
                if (role == Role.ADMIN) {
                    return "redirect:/admin/dashboard";
                } else if (role == Role.INSTITUTION) {
                    return "redirect:/institution/dashboard";
                } else if (role == Role.STUDENT || role == Role.PARENT) {
                    return "redirect:/student/dashboard";
                }
            }
        }
        // If not authenticated or user not found, redirect to login
        return "redirect:/login";
    }

    @GetMapping("/superadmin/dashboard")
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN') and authentication.name == 'superadmin'")
    public String superAdminDashboard(org.springframework.ui.Model model) {
        // Statistics
        long totalInstitutions = institutionService.getAllInstitutions().size();
        long totalCourses = courseService.getAllCourses().size();
        long totalExams = examService.getAllExams().size();
        long totalUsers = userService.getAllUsers().size();
        long totalArticles = articleService.getAllArticles().size();
        long totalQuestions = questionService.getAllQuestions().size();

        model.addAttribute("totalInstitutions", totalInstitutions);
        model.addAttribute("totalCourses", totalCourses);
        model.addAttribute("totalExams", totalExams);
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalArticles", totalArticles);
        model.addAttribute("totalQuestions", totalQuestions);

        // Calculate Revenue (Only relevant for Super Admin)
        double totalRevenue = institutionService.getAllInstitutions().stream()
                .filter(i -> i.getPaymentStatus() == com.vidyaloka.model.PaymentStatus.COMPLETED
                        && i.getPaymentAmount() != null)
                .mapToDouble(com.vidyaloka.model.Institution::getPaymentAmount)
                .sum();
        model.addAttribute("totalRevenue", totalRevenue);

        // Recent data
        model.addAttribute("recentInstitutions", institutionService.getAllInstitutions().stream().limit(5).toList());
        model.addAttribute("recentCourses", courseService.getAllCourses().stream().limit(5).toList());
        model.addAttribute("recentUsers", userService.getAllUsers().stream().limit(5).toList());

        // Pending Approvals
        model.addAttribute("pendingInstitutions", institutionService.getPendingInstitutions());

        return "admin/dashboard";
    }
}
