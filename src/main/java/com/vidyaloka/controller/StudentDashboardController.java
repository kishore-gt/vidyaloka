package com.vidyaloka.controller;

import com.vidyaloka.model.StudentProfile;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.UserRepository;
import com.vidyaloka.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/student")
public class StudentDashboardController {

        @Autowired
        private InstitutionService institutionService;

        @Autowired
        private ExamService examService;

        @Autowired
        private ArticleService articleService;

        @Autowired
        private QuestionService questionService;

        @Autowired
        private ScholarshipService scholarshipService;

        @Autowired
        private AICollegeRecommendationService aiRecommendationService;

        @Autowired
        private StudentProfileService studentProfileService;

        @Autowired
        private UserRepository userRepository;

        @Autowired
        private com.vidyaloka.service.AIFuturePlanningService futurePlanningService;

        @Autowired
        private com.vidyaloka.service.BlogService blogService;

        @Autowired
        private com.vidyaloka.service.QuizService quizService;

        @Autowired
        private com.vidyaloka.service.DailyChallengeService dailyChallengeService;

        @Autowired
        private com.vidyaloka.service.ProgressTrackerService progressTrackerService;

        @Autowired
        private com.vidyaloka.service.StudyPlannerService studyPlannerService;

        @Autowired
        private com.vidyaloka.service.StudentEducationService studentEducationService;

        @Autowired
        private com.vidyaloka.service.BookmarkService bookmarkService;

        @Autowired
        private com.vidyaloka.service.DeadlineReminderService deadlineReminderService;

        @Autowired
        private com.vidyaloka.service.EducationProgressionService educationProgressionService;

        @GetMapping("/dashboard")
        public String studentDashboard(Model model) {
                try {
                        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                        String username = auth != null ? auth.getName() : "Student";
                        model.addAttribute("username", username);

                        // Featured institutions (including nursery schools)
                        try {
                                var allInstitutions = institutionService.getAllInstitutions();
                                if (allInstitutions == null) {
                                        allInstitutions = new java.util.ArrayList<>();
                                }
                                var featuredInstitutions = allInstitutions.stream()
                                                .filter(inst -> inst != null && inst.getIsFeatured() != null && inst.getIsFeatured())
                                                .limit(6)
                                                .collect(Collectors.toList());
                                model.addAttribute("featuredInstitutions", featuredInstitutions);
                        } catch (Exception e) {
                                model.addAttribute("featuredInstitutions", new java.util.ArrayList<>());
                        }

                // AI-Powered Personalized College Recommendations
                StudentProfile studentProfile = null;
                if (auth != null && auth.isAuthenticated()) {
                        Optional<User> userOpt = userRepository.findByUsername(username);
                        if (userOpt.isPresent()) {
                                Optional<StudentProfile> profileOpt = studentProfileService.getStudentProfileByUser(userOpt.get());
                                if (profileOpt.isPresent()) {
                                        studentProfile = profileOpt.get();
                                        // Get AI recommendations for the student
                                        var aiRecommendations = aiRecommendationService.getAIRecommendations(studentProfile);
                                        model.addAttribute("aiRecommendations", aiRecommendations);
                                        model.addAttribute("hasProfile", true);
                                }
                        }
                }

                        if (studentProfile == null) {
                                // Show top-rated institutions if no profile
                                try {
                                        var allInstitutions = institutionService.getAllInstitutions();
                                        if (allInstitutions == null) {
                                                allInstitutions = new java.util.ArrayList<>();
                                        }
                                        var topInstitutions = allInstitutions.stream()
                                                        .filter(inst -> inst != null)
                                                        .sorted((a, b) -> Double.compare(
                                                                        (b.getRating() != null ? b.getRating() : 0.0),
                                                                        (a.getRating() != null ? a.getRating() : 0.0)))
                                                        .limit(5)
                                                        .collect(Collectors.toList());
                                        model.addAttribute("aiRecommendations", topInstitutions.stream()
                                                        .map(inst -> new com.vidyaloka.service.AICollegeRecommendationService.InstitutionRecommendation(
                                                                        inst, 0.0, "Top rated institution"))
                                                        .collect(Collectors.toList()));
                                        model.addAttribute("hasProfile", false);
                                } catch (Exception e) {
                                        model.addAttribute("aiRecommendations", new java.util.ArrayList<>());
                                        model.addAttribute("hasProfile", false);
                                }
                        }

                        // AI-Powered Future Planning
                        try {
                                var futurePlan = futurePlanningService.getFuturePlan(studentProfile);
                                model.addAttribute("futurePlan", futurePlan);
                        } catch (Exception e) {
                                model.addAttribute("futurePlan", null);
                        }

                        // Upcoming exams
                        try {
                                var upcomingExams = examService.getUpcomingExams();
                                if (upcomingExams != null) {
                                        model.addAttribute("upcomingExams", upcomingExams.stream()
                                                        .limit(5)
                                                        .collect(Collectors.toList()));
                                } else {
                                        model.addAttribute("upcomingExams", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("upcomingExams", new java.util.ArrayList<>());
                        }

                        // Latest articles
                        try {
                                var latestArticles = articleService.getLatestArticles();
                                if (latestArticles != null) {
                                        model.addAttribute("latestArticles", latestArticles.stream()
                                                        .limit(5)
                                                        .collect(Collectors.toList()));
                                } else {
                                        model.addAttribute("latestArticles", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("latestArticles", new java.util.ArrayList<>());
                        }

                        // Available scholarships
                        try {
                                var scholarships = scholarshipService.getAllScholarships();
                                if (scholarships != null) {
                                        model.addAttribute("scholarships", scholarships.stream()
                                                        .limit(5)
                                                        .collect(Collectors.toList()));
                                } else {
                                        model.addAttribute("scholarships", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("scholarships", new java.util.ArrayList<>());
                        }

                        // My questions (if any)
                        try {
                                var myQuestions = questionService.getAllQuestions();
                                if (myQuestions != null) {
                                        model.addAttribute("myQuestions", myQuestions.stream()
                                                        .limit(5)
                                                        .collect(Collectors.toList()));
                                } else {
                                        model.addAttribute("myQuestions", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("myQuestions", new java.util.ArrayList<>());
                        }

                        // Latest News & Current Affairs (useful for students)
                        try {
                                var allArticles = articleService.getAllArticles();
                                if (allArticles != null) {
                                        var latestNews = allArticles.stream()
                                                        .filter(a -> a != null && 
                                                                   (a.getCategory() == com.vidyaloka.model.Article.ArticleCategory.CURRENT_AFFAIRS ||
                                                                    a.getCategory() == com.vidyaloka.model.Article.ArticleCategory.EDUCATION_NEWS ||
                                                                    a.getCategory() == com.vidyaloka.model.Article.ArticleCategory.TECHNOLOGY_NEWS ||
                                                                    a.getCategory() == com.vidyaloka.model.Article.ArticleCategory.EXAM_NEWS))
                                                        .sorted((a, b) -> {
                                                                if (a.getPublishedDate() == null || b.getPublishedDate() == null) return 0;
                                                                return b.getPublishedDate().compareTo(a.getPublishedDate());
                                                        })
                                                        .limit(10)
                                                        .collect(Collectors.toList());
                                        model.addAttribute("latestNews", latestNews);
                                } else {
                                        model.addAttribute("latestNews", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("latestNews", new java.util.ArrayList<>());
                        }

                        // Trending News (Live articles)
                        try {
                                var liveArticles = articleService.getLiveArticles();
                                if (liveArticles != null) {
                                        var trendingNews = liveArticles.stream()
                                                        .filter(a -> a != null && 
                                                                   (a.getCategory() == com.vidyaloka.model.Article.ArticleCategory.CURRENT_AFFAIRS ||
                                                                    a.getCategory() == com.vidyaloka.model.Article.ArticleCategory.EDUCATION_NEWS ||
                                                                    a.getCategory() == com.vidyaloka.model.Article.ArticleCategory.EXAM_NEWS))
                                                        .limit(5)
                                                        .collect(Collectors.toList());
                                        model.addAttribute("trendingNews", trendingNews);
                                } else {
                                        model.addAttribute("trendingNews", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("trendingNews", new java.util.ArrayList<>());
                        }

                        // Educational Video Blogs
                        try {
                                var featuredBlogs = blogService.getFeaturedBlogs();
                                if (featuredBlogs != null) {
                                        model.addAttribute("featuredBlogs", featuredBlogs.stream()
                                                        .limit(6)
                                                        .collect(Collectors.toList()));
                                } else {
                                        model.addAttribute("featuredBlogs", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("featuredBlogs", new java.util.ArrayList<>());
                        }

                        try {
                                var videoBlogs = blogService.getVideoBlogs();
                                if (videoBlogs != null) {
                                        var latestVideoBlogs = videoBlogs.stream()
                                                        .filter(a -> a != null && a.getPublishedDate() != null)
                                                        .sorted((a, b) -> b.getPublishedDate().compareTo(a.getPublishedDate()))
                                                        .limit(8)
                                                        .collect(Collectors.toList());
                                        model.addAttribute("latestVideoBlogs", latestVideoBlogs);
                                } else {
                                        model.addAttribute("latestVideoBlogs", new java.util.ArrayList<>());
                                }
                        } catch (Exception e) {
                                model.addAttribute("latestVideoBlogs", new java.util.ArrayList<>());
                        }

                        // Interactive Features for Engagement
                        if (auth != null && auth.isAuthenticated()) {
                                Optional<User> userOpt = userRepository.findByUsername(username);
                                if (userOpt.isPresent()) {
                                        User user = userOpt.get();
                                        Long userId = user.getId();
                                        
                                        // Today's Progress
                                        try {
                                                var todayProgress = progressTrackerService.getTodayProgress(userId);
                                                model.addAttribute("todayProgress", todayProgress);
                                                model.addAttribute("streakDays", todayProgress != null ? todayProgress.getStreakDays() : 0);
                                        } catch (Exception e) {
                                                model.addAttribute("todayProgress", null);
                                                model.addAttribute("streakDays", 0);
                                        }

                                        // Active Quizzes
                                        try {
                                                var activeQuizzes = quizService.getActiveQuizzes();
                                                if (activeQuizzes != null) {
                                                        model.addAttribute("activeQuizzes", activeQuizzes.stream()
                                                                        .limit(5)
                                                                        .collect(Collectors.toList()));
                                                } else {
                                                        model.addAttribute("activeQuizzes", new java.util.ArrayList<>());
                                                }
                                        } catch (Exception e) {
                                                model.addAttribute("activeQuizzes", new java.util.ArrayList<>());
                                        }

                                        // Daily Challenges
                                        try {
                                                var todayChallenges = dailyChallengeService.getTodayChallenges();
                                                model.addAttribute("dailyChallenges", todayChallenges != null ? todayChallenges : new java.util.ArrayList<>());
                                        } catch (Exception e) {
                                                model.addAttribute("dailyChallenges", new java.util.ArrayList<>());
                                        }

                                        // Upcoming Tasks
                                        try {
                                                var upcomingTasks = studyPlannerService.getUpcomingTasks(userId);
                                                if (upcomingTasks != null) {
                                                        model.addAttribute("upcomingTasks", upcomingTasks.stream()
                                                                        .limit(5)
                                                                        .collect(Collectors.toList()));
                                                } else {
                                                        model.addAttribute("upcomingTasks", new java.util.ArrayList<>());
                                                }
                                        } catch (Exception e) {
                                                model.addAttribute("upcomingTasks", new java.util.ArrayList<>());
                                        }

                                        // Comprehensive Education Overview
                                        try {
                                                var educationOverview = studentEducationService.getStudentEducationOverview(userId);
                                                model.addAttribute("educationOverview", educationOverview);
                                        } catch (Exception e) {
                                                model.addAttribute("educationOverview", null);
                                        }
                                        
                                        // Education Goals
                                        try {
                                                var activeGoals = studentEducationService.getActiveGoals(userId);
                                                var completedGoals = studentEducationService.getCompletedGoals(userId);
                                                model.addAttribute("activeGoals", activeGoals != null ? activeGoals : new java.util.ArrayList<>());
                                                model.addAttribute("completedGoals", completedGoals != null ? completedGoals : new java.util.ArrayList<>());
                                        } catch (Exception e) {
                                                model.addAttribute("activeGoals", new java.util.ArrayList<>());
                                                model.addAttribute("completedGoals", new java.util.ArrayList<>());
                                        }
                                        
                                        // College Applications
                                        try {
                                                var applications = studentEducationService.getStudentApplications(userId);
                                                var activeApplications = studentEducationService.getActiveApplications(userId);
                                                var upcomingDeadlines = studentEducationService.getUpcomingDeadlines(userId);
                                                model.addAttribute("applications", applications != null ? applications : new java.util.ArrayList<>());
                                                model.addAttribute("activeApplications", activeApplications != null ? activeApplications : new java.util.ArrayList<>());
                                                model.addAttribute("upcomingDeadlines", upcomingDeadlines != null ? upcomingDeadlines : new java.util.ArrayList<>());
                                        } catch (Exception e) {
                                                model.addAttribute("applications", new java.util.ArrayList<>());
                                                model.addAttribute("activeApplications", new java.util.ArrayList<>());
                                                model.addAttribute("upcomingDeadlines", new java.util.ArrayList<>());
                                        }
                                        
                                        // Bookmarked Items
                                        try {
                                                var bookmarks = bookmarkService.getUserBookmarks(userId);
                                                model.addAttribute("bookmarks", bookmarks != null ? bookmarks : new java.util.ArrayList<>());
                                                model.addAttribute("bookmarkedInstitutions", 
                                                    bookmarkService.getBookmarksByType(userId, com.vidyaloka.model.Bookmark.BookmarkType.INSTITUTION));
                                                model.addAttribute("bookmarkedCourses", 
                                                    bookmarkService.getBookmarksByType(userId, com.vidyaloka.model.Bookmark.BookmarkType.COURSE));
                                                model.addAttribute("bookmarkedExams", 
                                                    bookmarkService.getBookmarksByType(userId, com.vidyaloka.model.Bookmark.BookmarkType.EXAM));
                                        } catch (Exception e) {
                                                model.addAttribute("bookmarks", new java.util.ArrayList<>());
                                                model.addAttribute("bookmarkedInstitutions", new java.util.ArrayList<>());
                                                model.addAttribute("bookmarkedCourses", new java.util.ArrayList<>());
                                                model.addAttribute("bookmarkedExams", new java.util.ArrayList<>());
                                        }
                                        
                                        // Deadline Reminders
                                        try {
                                                var upcomingDeadlineReminders = deadlineReminderService.getUpcomingDeadlines(userId);
                                                var highPriorityDeadlines = deadlineReminderService.getHighPriorityDeadlines(userId);
                                                model.addAttribute("deadlineReminders", upcomingDeadlineReminders != null ? upcomingDeadlineReminders : new java.util.ArrayList<>());
                                                model.addAttribute("highPriorityDeadlines", highPriorityDeadlines != null ? highPriorityDeadlines : new java.util.ArrayList<>());
                                        } catch (Exception e) {
                                                model.addAttribute("deadlineReminders", new java.util.ArrayList<>());
                                                model.addAttribute("highPriorityDeadlines", new java.util.ArrayList<>());
                                        }
                                        
                                        // Education Progression Path
                                        if (studentProfile != null) {
                                                try {
                                                        var educationPath = educationProgressionService.generateEducationPath(studentProfile);
                                                        model.addAttribute("educationPath", educationPath);
                                                } catch (Exception e) {
                                                        model.addAttribute("educationPath", null);
                                                }
                                        }
                                        
                                        // Education History
                                        try {
                                                var educationHistory = studentEducationService.getStudentEducationHistory(userId);
                                                model.addAttribute("educationHistory", educationHistory != null ? educationHistory : new java.util.ArrayList<>());
                                        } catch (Exception e) {
                                                model.addAttribute("educationHistory", new java.util.ArrayList<>());
                                        }
                                }
                        }

                        return "student/dashboard";
                } catch (Exception e) {
                        org.slf4j.LoggerFactory.getLogger(StudentDashboardController.class).error("Error loading student dashboard: {}", e.getMessage(), e);
                        // Return minimal safe state
                        model.addAttribute("username", "Student");
                        model.addAttribute("featuredInstitutions", new java.util.ArrayList<>());
                        model.addAttribute("aiRecommendations", new java.util.ArrayList<>());
                        model.addAttribute("hasProfile", false);
                        model.addAttribute("upcomingExams", new java.util.ArrayList<>());
                        model.addAttribute("latestArticles", new java.util.ArrayList<>());
                        model.addAttribute("scholarships", new java.util.ArrayList<>());
                        model.addAttribute("myQuestions", new java.util.ArrayList<>());
                        model.addAttribute("latestNews", new java.util.ArrayList<>());
                        model.addAttribute("trendingNews", new java.util.ArrayList<>());
                        model.addAttribute("featuredBlogs", new java.util.ArrayList<>());
                        model.addAttribute("latestVideoBlogs", new java.util.ArrayList<>());
                        return "student/dashboard";
                }
        }
}
