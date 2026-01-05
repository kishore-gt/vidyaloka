package com.vidyaloka.controller;

import com.vidyaloka.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import com.vidyaloka.dto.BulkUploadResult;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @Autowired
    private InstitutionService institutionService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private ExamService examService;

    @Autowired
    private UserService userService;

    @Autowired
    private ArticleService articleService;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private com.vidyaloka.repository.EnrollmentRepository enrollmentRepository;

    @Autowired
    private AnswerService answerService;

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        try {
            // Statistics
            long totalInstitutions = 0;
            long totalCourses = 0;
            long totalExams = 0;
            long totalUsers = 0;
            long totalArticles = 0;
            long totalQuestions = 0;
            
            try {
                var institutions = institutionService.getAllInstitutions();
                totalInstitutions = institutions != null ? institutions.size() : 0;
            } catch (Exception e) {
                totalInstitutions = 0;
            }
            
            try {
                var courses = courseService.getAllCourses();
                totalCourses = courses != null ? courses.size() : 0;
            } catch (Exception e) {
                totalCourses = 0;
            }
            
            try {
                var exams = examService.getAllExams();
                totalExams = exams != null ? exams.size() : 0;
            } catch (Exception e) {
                totalExams = 0;
            }
            
            try {
                var users = userService.getAllUsers();
                totalUsers = users != null ? users.size() : 0;
            } catch (Exception e) {
                totalUsers = 0;
            }
            
            try {
                var articles = articleService.getAllArticles();
                totalArticles = articles != null ? articles.size() : 0;
            } catch (Exception e) {
                totalArticles = 0;
            }
            
            try {
                var questions = questionService.getAllQuestions();
                totalQuestions = questions != null ? questions.size() : 0;
            } catch (Exception e) {
                totalQuestions = 0;
            }

            model.addAttribute("totalInstitutions", totalInstitutions);
            model.addAttribute("totalCourses", totalCourses);
            model.addAttribute("totalExams", totalExams);
            model.addAttribute("totalUsers", totalUsers);
            model.addAttribute("totalArticles", totalArticles);
            model.addAttribute("totalQuestions", totalQuestions);

            // Calculate Revenue
            double totalRevenue = 0.0;
            try {
                var allInstitutions = institutionService.getAllInstitutions();
                if (allInstitutions != null) {
                    totalRevenue = allInstitutions.stream()
                            .filter(i -> i != null && 
                                       i.getPaymentStatus() == com.vidyaloka.model.PaymentStatus.COMPLETED
                                       && i.getPaymentAmount() != null)
                            .mapToDouble(com.vidyaloka.model.Institution::getPaymentAmount)
                            .sum();
                }
            } catch (Exception e) {
                totalRevenue = 0.0;
            }
            model.addAttribute("totalRevenue", totalRevenue);

            // Recent data
            try {
                var institutions = institutionService.getAllInstitutions();
                model.addAttribute("recentInstitutions", institutions != null ? 
                    institutions.stream().filter(i -> i != null).limit(5).collect(java.util.stream.Collectors.toList()) : 
                    new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("recentInstitutions", new java.util.ArrayList<>());
            }
            
            try {
                var courses = courseService.getAllCourses();
                model.addAttribute("recentCourses", courses != null ? 
                    courses.stream().filter(c -> c != null).limit(5).collect(java.util.stream.Collectors.toList()) : 
                    new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("recentCourses", new java.util.ArrayList<>());
            }
            
            try {
                var users = userService.getAllUsers();
                model.addAttribute("recentUsers", users != null ? 
                    users.stream().filter(u -> u != null).limit(5).collect(java.util.stream.Collectors.toList()) : 
                    new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("recentUsers", new java.util.ArrayList<>());
            }

            // Pending Approvals
            try {
                model.addAttribute("pendingInstitutions", institutionService.getPendingInstitutions());
            } catch (Exception e) {
                model.addAttribute("pendingInstitutions", new java.util.ArrayList<>());
            }

            return "admin/dashboard";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(AdminDashboardController.class).error("Error loading admin dashboard: {}", e.getMessage(), e);
            model.addAttribute("totalInstitutions", 0);
            model.addAttribute("totalCourses", 0);
            model.addAttribute("totalExams", 0);
            model.addAttribute("totalUsers", 0);
            model.addAttribute("totalArticles", 0);
            model.addAttribute("totalQuestions", 0);
            model.addAttribute("totalRevenue", 0.0);
            model.addAttribute("recentInstitutions", new java.util.ArrayList<>());
            model.addAttribute("recentCourses", new java.util.ArrayList<>());
            model.addAttribute("recentUsers", new java.util.ArrayList<>());
            model.addAttribute("pendingInstitutions", new java.util.ArrayList<>());
            return "admin/dashboard";
        }
    }

    // Delete endpoints
    @PostMapping("/institutions/{id}/delete")
    public String deleteInstitution(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            institutionService.deleteInstitution(id);
            redirectAttributes.addFlashAttribute("success", "Institution deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete institution: " + e.getMessage());
        }
        return "redirect:/admin/institutions";
    }

    @PostMapping("/courses/{id}/delete")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            courseService.deleteCourse(id);
            redirectAttributes.addFlashAttribute("success", "Course deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete course: " + e.getMessage());
        }
        return "redirect:/admin/courses";
    }

    @PostMapping("/exams/{id}/delete")
    public String deleteExam(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            examService.deleteExam(id);
            redirectAttributes.addFlashAttribute("success", "Exam deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete exam: " + e.getMessage());
        }
        return "redirect:/admin/exams";
    }

    @PostMapping("/articles/{id}/delete")
    public String deleteArticle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            articleService.deleteArticle(id);
            redirectAttributes.addFlashAttribute("success", "Article deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete article: " + e.getMessage());
        }
        return "redirect:/admin/articles";
    }

    @PostMapping("/questions/{id}/delete")
    public String deleteQuestion(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            questionService.deleteQuestion(id);
            redirectAttributes.addFlashAttribute("success", "Question deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete question: " + e.getMessage());
        }
        return "redirect:/qa-forum";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            userService.deleteUser(id);
            redirectAttributes.addFlashAttribute("success", "User deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete user: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    // Questions management
    @GetMapping("/questions")
    public String manageQuestions(Model model) {
        try {
            var questions = questionService.getAllQuestions();
            model.addAttribute("questions", questions);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to load questions: " + e.getMessage());
            model.addAttribute("questions", java.util.Collections.emptyList());
        }
        return "admin/questions";
    }

    @PostMapping("/questions/{id}/reply")
    public String replyToQuestion(@PathVariable Long id, @RequestParam String content,
            org.springframework.security.core.Authentication authentication,
            RedirectAttributes redirectAttributes) {
        try {
            var questionOpt = questionService.getQuestionById(id);
            if (questionOpt.isPresent()) {
                var question = questionOpt.get();
                var user = userService.findByUsername(authentication.getName()).orElseThrow();

                com.vidyaloka.model.Answer answer = new com.vidyaloka.model.Answer();
                answer.setContent(content);
                answer.setQuestion(question);
                answer.setAnsweredBy(user);
                answer.setAnsweredDate(java.time.LocalDateTime.now());
                answer.setUpvotes(0);
                answer.setIsAccepted(false);

                answerService.saveAnswer(answer);
                redirectAttributes.addFlashAttribute("success", "Reply posted successfully");
            } else {
                redirectAttributes.addFlashAttribute("error", "Question not found");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to post reply: " + e.getMessage());
        }
        return "redirect:/admin/questions";
    }

    // Users management page
    @GetMapping("/users")
    public String manageUsers(Model model) {
        try {
            var users = userService.getAllUsers();
            model.addAttribute("users", users);
            model.addAttribute("totalUsers", users.size());
            System.out.println("Loading users page. Total users: " + users.size());
        } catch (Exception e) {
            System.err.println("Error loading users: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Failed to load users: " + e.getMessage());
            model.addAttribute("users", java.util.Collections.emptyList());
        }
        return "admin/users";
    }

    // Edit user page
    @GetMapping("/users/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        try {
            var userOpt = userService.getUserById(id);
            if (userOpt.isEmpty()) {
                return "redirect:/admin/users";
            }
            model.addAttribute("user", userOpt.get());
            model.addAttribute("roles", com.vidyaloka.model.User.Role.values());
            return "admin/edit-user";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/admin/users";
        }
    }

    // Update user
    @PostMapping("/users/{id}")
    public String updateUser(@PathVariable Long id, @ModelAttribute com.vidyaloka.model.User user,
            RedirectAttributes redirectAttributes) {
        try {
            user.setId(id);
            userService.updateUser(user);
            redirectAttributes.addFlashAttribute("success", "User updated successfully");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Failed to update user: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    // Enrollments management page
    @GetMapping("/enrollments")
    public String manageEnrollments(Model model) {
        try {
            var enrollments = enrollmentRepository.findAll();
            model.addAttribute("enrollments", enrollments);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to load enrollments: " + e.getMessage());
            model.addAttribute("enrollments", java.util.Collections.emptyList());
        }
        return "admin/enrollments";
    }

    // Institutions management page
    @GetMapping("/institutions")
    public String manageInstitutions(Model model) {
        try {
            var institutions = institutionService.getAllInstitutions();
            if (institutions == null) {
                institutions = new java.util.ArrayList<>();
            }

            // Categorize institutions
            List<com.vidyaloka.model.Institution> nurserySchools = new ArrayList<>();
            List<com.vidyaloka.model.Institution> schools = new ArrayList<>();
            List<com.vidyaloka.model.Institution> engineeringColleges = new ArrayList<>();
            List<com.vidyaloka.model.Institution> mbaColleges = new ArrayList<>();
            List<com.vidyaloka.model.Institution> designColleges = new ArrayList<>();
            List<com.vidyaloka.model.Institution> others = new ArrayList<>();

            for (com.vidyaloka.model.Institution inst : institutions) {
                if (inst == null) continue;
                java.util.Set<com.vidyaloka.model.Institution.InstitutionCategory> categories = inst.getCategories();
                com.vidyaloka.model.Institution.InstitutionType type = inst.getType();
                String nameLower = inst.getName() != null ? inst.getName().toLowerCase() : "";

                // Prioritize explicit categories if available
                if (categories != null && !categories.isEmpty()) {
                    if (categories.contains(com.vidyaloka.model.Institution.InstitutionCategory.NURSERY)) {
                        nurserySchools.add(inst);
                    }
                    if (categories.contains(com.vidyaloka.model.Institution.InstitutionCategory.SCHOOL)) {
                        schools.add(inst);
                    }
                    if (categories.contains(com.vidyaloka.model.Institution.InstitutionCategory.ENGINEERING)) {
                        engineeringColleges.add(inst);
                    }
                    if (categories.contains(com.vidyaloka.model.Institution.InstitutionCategory.MBA)) {
                        mbaColleges.add(inst);
                    }
                    if (categories.contains(com.vidyaloka.model.Institution.InstitutionCategory.DESIGN)) {
                        designColleges.add(inst);
                    }
                    // 'Abroad' is handled by the dedicated study-abroad page/filter
                } else {
                    // Fallback to legacy logic
                    if (type == com.vidyaloka.model.Institution.InstitutionType.NURSERY_SCHOOL ||
                            type == com.vidyaloka.model.Institution.InstitutionType.PRE_PRIMARY_SCHOOL) {
                        nurserySchools.add(inst);
                    } else if (type == com.vidyaloka.model.Institution.InstitutionType.SCHOOL ||
                            type == com.vidyaloka.model.Institution.InstitutionType.PRIMARY_SCHOOL ||
                            type == com.vidyaloka.model.Institution.InstitutionType.MIDDLE_SCHOOL ||
                            type == com.vidyaloka.model.Institution.InstitutionType.SECONDARY_SCHOOL ||
                            type == com.vidyaloka.model.Institution.InstitutionType.HIGHER_SECONDARY_SCHOOL ||
                            type == com.vidyaloka.model.Institution.InstitutionType.HIGH_SCHOOL) {
                        schools.add(inst);
                    } else {
                        // Colleges and Universities - Try to categorize by name keywords
                        if (nameLower.contains("engineering") || nameLower.contains("technology")
                                || nameLower.contains("tech")) {
                            engineeringColleges.add(inst);
                        } else if (nameLower.contains("management") || nameLower.contains("business")
                                || nameLower.contains("mba")) {
                            mbaColleges.add(inst);
                        } else if (nameLower.contains("design") || nameLower.contains("fashion")
                                || nameLower.contains("art")) {
                            designColleges.add(inst);
                        } else {
                            others.add(inst);
                        }
                    }
                }
            }

            model.addAttribute("institutions", institutions); // Keep original for total count/fallback
            model.addAttribute("nurserySchools", nurserySchools);
            model.addAttribute("schools", schools);
            model.addAttribute("engineeringColleges", engineeringColleges);
            model.addAttribute("mbaColleges", mbaColleges);
            model.addAttribute("designColleges", designColleges);
            model.addAttribute("others", others);

            System.out.println("Loading admin institutions page. Total: " + institutions.size());
        } catch (Exception e) {
            System.err.println("Error loading institutions: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Failed to load institutions: " + e.getMessage());
            model.addAttribute("institutions", java.util.Collections.emptyList());
        }
        return "admin/institutions";
    }

    @GetMapping("/study-abroad")
    public String manageStudyAbroad(Model model) {
        try {
            var allInstitutions = institutionService.getAllInstitutions();
            var institutions = allInstitutions.stream()
                    .filter(i -> (i.getCountry() != null && !i.getCountry().isEmpty()) ||
                            (i.getCategories() != null && i.getCategories()
                                    .contains(com.vidyaloka.model.Institution.InstitutionCategory.ABROAD)))
                    .collect(Collectors.toList());
            model.addAttribute("institutions", institutions);
            System.out.println("Loading admin study-abroad page. Total: " + institutions.size());
        } catch (Exception e) {
            System.err.println("Error loading study abroad institutions: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Failed to load institutions: " + e.getMessage());
            model.addAttribute("institutions", java.util.Collections.emptyList());
        }
        return "admin/study-abroad";
    }

    @GetMapping("/institutions/upload")
    public String uploadInstitutionsPage() {
        return "admin/upload-institutions";
    }

    @PostMapping("/institutions/upload")
    public String uploadInstitutions(@RequestParam(value = "urls", required = false) String urls,
            @RequestParam(value = "file", required = false) MultipartFile file,
            RedirectAttributes redirectAttributes) {
        List<String> urlList = new ArrayList<>();

        // Process text area
        if (urls != null && !urls.trim().isEmpty()) {
            String[] splitUrls = urls.split("\\r?\\n"); // Split by new line
            urlList.addAll(Arrays.asList(splitUrls));
        }

        // Process file
        if (file != null && !file.isEmpty()) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
                List<String> fileUrls = reader.lines().collect(Collectors.toList());
                urlList.addAll(fileUrls);
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Failed to process file: " + e.getMessage());
                return "redirect:/admin/institutions/upload";
            }
        }

        if (urlList.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Please provide URLs or upload a file.");
            return "redirect:/admin/institutions/upload";
        }

        BulkUploadResult result = institutionService.processBulkUrls(urlList);

        StringBuilder message = new StringBuilder();
        message.append("Process Complete. Success: ").append(result.getSuccessCount());
        message.append(", Skipped: ").append(result.getSkippedCount());
        message.append(", Failed: ").append(result.getFailedCount());

        if (result.getFailedCount() > 0) {
            // Maybe show some details but keep it short for flash attribute
        }

        redirectAttributes.addFlashAttribute("success", message.toString());
        return "redirect:/admin/institutions";
    }

    @GetMapping("/institutions/{id}/edit")
    public String editInstitution(@PathVariable Long id, Model model) {
        try {
            var institutionOpt = institutionService.getInstitutionById(id);
            if (institutionOpt.isEmpty()) {
                return "redirect:/admin/institutions";
            }
            model.addAttribute("institution", institutionOpt.get());
            model.addAttribute("institutionTypes", com.vidyaloka.model.Institution.InstitutionType.values());
            model.addAttribute("institutionCategories", com.vidyaloka.model.Institution.InstitutionCategory.values());
            model.addAttribute("countries", StudyAbroadController.COUNTRIES);
            return "admin/edit-institution";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/admin/institutions";
        }
    }

    @PostMapping("/institutions/{id}/edit")
    public String updateInstitution(@PathVariable Long id, @ModelAttribute com.vidyaloka.model.Institution institution,
            RedirectAttributes redirectAttributes) {
        try {
            var existingOpt = institutionService.getInstitutionById(id);
            if (existingOpt.isPresent()) {
                var existing = existingOpt.get();

                // Update editable fields
                existing.setName(institution.getName());
                existing.setType(institution.getType());
                existing.setEstablishedYear(institution.getEstablishedYear());
                existing.setLocation(institution.getLocation());
                existing.setCountry(institution.getCountry());
                existing.setDescription(institution.getDescription());
                existing.setAdmissionProcess(institution.getAdmissionProcess());
                existing.setWebsite(institution.getWebsite());
                existing.setRating(institution.getRating());
                existing.setApprovedBy(institution.getApprovedBy());
                existing.setAccreditation(institution.getAccreditation());
                existing.setFacilities(institution.getFacilities());
                existing.setTotalStudents(institution.getTotalStudents());
                existing.setFacultyCount(institution.getFacultyCount());
                existing.setPlacementRate(institution.getPlacementRate());
                existing.setHighestPackage(institution.getHighestPackage());
                existing.setAveragePackage(institution.getAveragePackage());
                existing.setLogoUrl(institution.getLogoUrl());
                existing.setImageUrl(institution.getImageUrl());
                existing.setBrochureUrl(institution.getBrochureUrl());
                existing.setIsVerified(institution.getIsVerified());
                existing.setIsFeatured(institution.getIsFeatured());
                existing.setCategories(institution.getCategories());

                // Preserve protected fields (paymentStatus, user, etc.) are already in
                // 'existing'

                institutionService.saveInstitution(existing);
                redirectAttributes.addFlashAttribute("success", "Institution updated successfully");
            } else {
                redirectAttributes.addFlashAttribute("error", "Institution not found");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update institution: " + e.getMessage());
        }
        return "redirect:/admin/institutions";
    }

    // Courses management
    @GetMapping("/courses")
    public String manageCourses(Model model) {
        try {
            var courses = courseService.getAllCourses();
            model.addAttribute("courses", courses);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to load courses: " + e.getMessage());
            model.addAttribute("courses", java.util.Collections.emptyList());
        }
        return "admin/courses";
    }

    @GetMapping("/courses/{id}/edit")
    public String editCourse(@PathVariable Long id, Model model) {
        try {
            var courseOpt = courseService.getCourseById(id);
            if (courseOpt.isEmpty()) {
                return "redirect:/admin/courses";
            }
            model.addAttribute("course", courseOpt.get());
            model.addAttribute("institutions", institutionService.getAllActiveInstitutions());
            model.addAttribute("categories", com.vidyaloka.model.Course.CourseCategory.values());
            model.addAttribute("degrees", com.vidyaloka.model.Course.DegreeLevel.values());
            model.addAttribute("modes", com.vidyaloka.model.Course.CourseMode.values());
            return "admin/edit-course";
        } catch (Exception e) {
            return "redirect:/admin/courses";
        }
    }

    @PostMapping("/courses/{id}/edit")
    public String updateCourse(@PathVariable Long id, @ModelAttribute com.vidyaloka.model.Course course,
            RedirectAttributes redirectAttributes) {
        try {
            course.setId(id);
            courseService.saveCourse(course);
            redirectAttributes.addFlashAttribute("success", "Course updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update course: " + e.getMessage());
        }
        return "redirect:/admin/courses";
    }

    @GetMapping("/courses/add")
    public String addCourse(Model model) {
        model.addAttribute("course", new com.vidyaloka.model.Course());
        model.addAttribute("institutions", institutionService.getAllInstitutions());
        model.addAttribute("categories", com.vidyaloka.model.Course.CourseCategory.values());
        model.addAttribute("degrees", com.vidyaloka.model.Course.DegreeLevel.values());
        model.addAttribute("modes", com.vidyaloka.model.Course.CourseMode.values());
        return "admin/add-course";
    }

    @PostMapping("/courses/add")
    public String saveNewCourse(@ModelAttribute com.vidyaloka.model.Course course,
            RedirectAttributes redirectAttributes) {
        try {
            courseService.saveCourse(course);
            redirectAttributes.addFlashAttribute("success", "Course added successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add course: " + e.getMessage());
        }
        return "redirect:/admin/courses";
    }

    // Exams management
    @GetMapping("/exams")
    public String manageExams(Model model) {
        try {
            var exams = examService.getAllExams();
            model.addAttribute("exams", exams);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to load exams: " + e.getMessage());
            model.addAttribute("exams", java.util.Collections.emptyList());
        }
        return "admin/exams";
    }

    @GetMapping("/exams/{id}/edit")
    public String editExam(@PathVariable Long id, Model model) {
        try {
            var examOpt = examService.getExamById(id);
            if (examOpt.isEmpty()) {
                return "redirect:/admin/exams";
            }
            model.addAttribute("exam", examOpt.get());
            model.addAttribute("levels", com.vidyaloka.model.Exam.ExamLevel.values());
            model.addAttribute("categories", com.vidyaloka.model.Exam.ExamCategory.values());
            return "admin/edit-exam";
        } catch (Exception e) {
            return "redirect:/admin/exams";
        }
    }

    @PostMapping("/exams/{id}/edit")
    public String updateExam(@PathVariable Long id, @ModelAttribute com.vidyaloka.model.Exam exam,
            RedirectAttributes redirectAttributes) {
        try {
            exam.setId(id);
            examService.saveExam(exam);
            redirectAttributes.addFlashAttribute("success", "Exam updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update exam: " + e.getMessage());
        }
        return "redirect:/admin/exams";
    }

    // Articles management
    @GetMapping("/articles")
    public String manageArticles(Model model) {
        try {
            var articles = articleService.getAllArticles();
            model.addAttribute("articles", articles);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to load articles: " + e.getMessage());
            model.addAttribute("articles", java.util.Collections.emptyList());
        }
        return "admin/articles";
    }

    @GetMapping("/articles/{id}/edit")
    public String editArticle(@PathVariable Long id, Model model) {
        try {
            var articleOpt = articleService.getArticleById(id);
            if (articleOpt.isEmpty()) {
                return "redirect:/admin/articles";
            }
            model.addAttribute("article", articleOpt.get());
            model.addAttribute("categories", com.vidyaloka.model.Article.ArticleCategory.values());
            return "admin/edit-article";
        } catch (Exception e) {
            return "redirect:/admin/articles";
        }
    }

    @PostMapping("/articles/{id}/edit")
    public String updateArticle(@PathVariable Long id, @ModelAttribute com.vidyaloka.model.Article article,
            RedirectAttributes redirectAttributes) {
        try {
            article.setId(id);
            articleService.saveArticle(article);
            redirectAttributes.addFlashAttribute("success", "Article updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update article: " + e.getMessage());
        }
        return "redirect:/admin/articles";
    }

    @PostMapping("/institution/{id}/approve")
    public String approveInstitution(@PathVariable Long id, RedirectAttributes redirectAttributes,
            org.springframework.security.core.Authentication authentication) {
        return institutionService.getInstitutionById(id).map(institution -> {
            institution.setIsVerified(true);
            institutionService.saveInstitution(institution);

            com.vidyaloka.model.User user = institution.getUser();
            if (user != null) {
                userService.enableUser(user);
            }
            redirectAttributes.addFlashAttribute("success",
                    "Institution " + institution.getName() + " approved successfully.");

            if (authentication != null && "superadmin".equals(authentication.getName())) {
                return "redirect:/superadmin/dashboard";
            }
            return "redirect:/admin/dashboard";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("error", "Institution not found.");
            if (authentication != null && "superadmin".equals(authentication.getName())) {
                return "redirect:/superadmin/dashboard";
            }
            return "redirect:/admin/dashboard";
        });
    }

    @PostMapping("/institution/{id}/reject")
    public String rejectInstitution(@PathVariable Long id, RedirectAttributes redirectAttributes,
            org.springframework.security.core.Authentication authentication) {
        return institutionService.getInstitutionById(id).map(institution -> {
            com.vidyaloka.model.User user = institution.getUser();
            String name = institution.getName();

            institutionService.deleteInstitution(id);
            if (user != null) {
                userService.deleteUser(user.getId());
            }

            redirectAttributes.addFlashAttribute("success", "Institution " + name + " rejected and removed.");
            if (authentication != null && "superadmin".equals(authentication.getName())) {
                return "redirect:/superadmin/dashboard";
            }
            return "redirect:/admin/dashboard";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("error", "Institution not found.");
            if (authentication != null && "superadmin".equals(authentication.getName())) {
                return "redirect:/superadmin/dashboard";
            }
            return "redirect:/admin/dashboard";
        });
    }
}
