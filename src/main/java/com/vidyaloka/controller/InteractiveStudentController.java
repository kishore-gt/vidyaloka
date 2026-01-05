package com.vidyaloka.controller;

import com.vidyaloka.model.*;
import com.vidyaloka.model.Quiz.QuizCategory;
import com.vidyaloka.model.Bookmark.BookmarkType;
import com.vidyaloka.service.*;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@Controller
@RequestMapping("/student/interactive")
public class InteractiveStudentController {

    @Autowired
    private QuizService quizService;

    @Autowired
    private BookmarkService bookmarkService;

    @Autowired
    private StudyPlannerService studyPlannerService;

    @Autowired
    private StudyNoteService studyNoteService;

    @Autowired
    private FlashcardService flashcardService;

    @Autowired
    private ProgressTrackerService progressTrackerService;

    @Autowired
    private DailyChallengeService dailyChallengeService;

    @Autowired
    private UserRepository userRepository;

    // ==================== QUIZ FEATURES ====================

    @GetMapping("/quizzes")
    public String quizzes(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String level,
            Model model,
            Authentication authentication) {
        
        List<Quiz> quizzes;
        
        if (category != null && !category.isEmpty()) {
            try {
                QuizCategory quizCategory = QuizCategory.valueOf(category.toUpperCase());
                quizzes = quizService.getQuizzesByCategory(quizCategory);
            } catch (IllegalArgumentException e) {
                quizzes = quizService.getActiveQuizzes();
            }
        } else {
            quizzes = quizService.getActiveQuizzes();
        }

        model.addAttribute("quizzes", quizzes);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("categories", QuizCategory.values());

        // Get user's recent attempts if authenticated
        if (authentication != null && authentication.isAuthenticated()) {
            User user = userRepository.findByUsername(authentication.getName()).orElse(null);
            if (user != null) {
                List<QuizAttempt> recentAttempts = quizService.getUserAttempts(user.getId());
                model.addAttribute("recentAttempts", recentAttempts);
            }
        }

        return "student/quizzes";
    }

    @GetMapping("/quizzes/{id}")
    public String quizDetail(@PathVariable Long id, Model model, Authentication authentication) {
        Quiz quiz = quizService.getQuizById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
        
        model.addAttribute("quiz", quiz);
        
        if (authentication != null && authentication.isAuthenticated()) {
            User user = userRepository.findByUsername(authentication.getName()).orElse(null);
            if (user != null) {
                List<QuizAttempt> attempts = quizService.getQuizAttempts(id).stream()
                        .filter(a -> a.getUser().getId().equals(user.getId()))
                        .collect(java.util.stream.Collectors.toList());
                model.addAttribute("userAttempts", attempts);
            }
        }

        return "student/quiz-detail";
    }

    @PostMapping("/quizzes/{id}/submit")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> submitQuiz(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request,
            Authentication authentication) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                response.put("success", false);
                response.put("error", "User not authenticated");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            @SuppressWarnings("unchecked")
            Map<String, Integer> answersMap = (Map<String, Integer>) request.get("answers");
            Map<Long, Integer> answers = new HashMap<>();
            
            if (answersMap != null) {
                for (Map.Entry<String, Integer> entry : answersMap.entrySet()) {
                    answers.put(Long.parseLong(entry.getKey()), entry.getValue());
                }
            }

            Integer timeTaken = (Integer) request.getOrDefault("timeTakenSeconds", 0);
            
            QuizAttempt attempt = quizService.submitQuiz(id, user.getId(), answers, timeTaken);
            
            response.put("success", true);
            response.put("attempt", attempt);
            response.put("score", attempt.getScore());
            response.put("percentage", attempt.getPercentage());
            response.put("isPassed", attempt.getIsPassed());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ==================== BOOKMARKS ====================

    @GetMapping("/bookmarks")
    public String bookmarks(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Bookmark> bookmarks = bookmarkService.getUserBookmarks(user.getId());
        model.addAttribute("bookmarks", bookmarks);

        return "student/bookmarks";
    }

    @PostMapping("/bookmarks/add")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addBookmark(
            @RequestBody Map<String, Object> request,
            Authentication authentication) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            BookmarkType type = BookmarkType.valueOf(request.get("type").toString().toUpperCase());
            Long entityId = Long.parseLong(request.get("entityId").toString());
            String entityName = request.get("entityName").toString();
            String notes = (String) request.getOrDefault("notes", "");

            Bookmark bookmark = bookmarkService.addBookmark(user.getId(), type, entityId, entityName, notes);
            
            response.put("success", true);
            response.put("bookmark", bookmark);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/bookmarks/remove")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> removeBookmark(
            @RequestParam String type,
            @RequestParam Long entityId,
            Authentication authentication) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            BookmarkType bookmarkType = BookmarkType.valueOf(type.toUpperCase());
            bookmarkService.removeBookmark(user.getId(), bookmarkType, entityId);
            
            response.put("success", true);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ==================== STUDY PLANNER ====================

    @GetMapping("/planner")
    public String studyPlanner(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<StudyPlanner> todayTasks = studyPlannerService.getTasksForDate(user.getId(), LocalDate.now());
        List<StudyPlanner> upcomingTasks = studyPlannerService.getUpcomingTasks(user.getId());

        model.addAttribute("todayTasks", todayTasks);
        model.addAttribute("upcomingTasks", upcomingTasks);

        return "student/study-planner";
    }

    @PostMapping("/planner/create")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> createTask(
            @RequestBody StudyPlanner task,
            Authentication authentication) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            StudyPlanner createdTask = studyPlannerService.createTask(user.getId(), task);
            
            response.put("success", true);
            response.put("task", createdTask);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ==================== STUDY NOTES ====================

    @GetMapping("/notes")
    public String studyNotes(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<StudyNote> notes = studyNoteService.getUserNotes(user.getId());
        List<StudyNote> pinnedNotes = studyNoteService.getPinnedNotes(user.getId());

        model.addAttribute("notes", notes);
        model.addAttribute("pinnedNotes", pinnedNotes);

        return "student/study-notes";
    }

    @PostMapping("/notes/create")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> createNote(
            @RequestBody StudyNote note,
            Authentication authentication) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            StudyNote createdNote = studyNoteService.createNote(user.getId(), note);
            
            response.put("success", true);
            response.put("note", createdNote);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    // ==================== FLASHCARDS ====================

    @GetMapping("/flashcards")
    public String flashcards(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Flashcard> flashcards = flashcardService.getUserFlashcards(user.getId());
        List<Flashcard> dueCards = flashcardService.getDueFlashcards(user.getId());

        model.addAttribute("flashcards", flashcards);
        model.addAttribute("dueCards", dueCards);

        return "student/flashcards";
    }

    // ==================== PROGRESS TRACKER ====================

    @GetMapping("/progress")
    public String progress(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        ProgressTracker todayProgress = progressTrackerService.getTodayProgress(user.getId());
        
        model.addAttribute("todayProgress", todayProgress);
        model.addAttribute("streakDays", todayProgress.getStreakDays());

        return "student/progress";
    }

    // ==================== DAILY CHALLENGES ====================

    @GetMapping("/challenges")
    public String challenges(Model model, Authentication authentication) {
        List<DailyChallenge> challenges = dailyChallengeService.getTodayChallenges();
        model.addAttribute("challenges", challenges);

        if (authentication != null && authentication.isAuthenticated()) {
            User user = userRepository.findByUsername(authentication.getName()).orElse(null);
            if (user != null) {
                Map<Long, ChallengeCompletion> userProgress = new HashMap<>();
                for (DailyChallenge challenge : challenges) {
                    dailyChallengeService.getUserChallengeProgress(user.getId(), challenge.getId())
                            .ifPresent(completion -> userProgress.put(challenge.getId(), completion));
                }
                model.addAttribute("userProgress", userProgress);
            }
        }

        return "student/daily-challenges";
    }

    // ==================== DASHBOARD SUMMARY ====================

    @GetMapping("/dashboard-summary")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getDashboardSummary(Authentication authentication) {
        Map<String, Object> summary = new HashMap<>();
        
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                summary.put("success", false);
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(summary);
            }

            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Get today's progress
            ProgressTracker progress = progressTrackerService.getTodayProgress(user.getId());
            summary.put("todayProgress", progress);

            // Get today's challenges
            List<DailyChallenge> challenges = dailyChallengeService.getTodayChallenges();
            summary.put("todayChallenges", challenges);

            // Get upcoming tasks
            List<StudyPlanner> upcomingTasks = studyPlannerService.getUpcomingTasks(user.getId());
            summary.put("upcomingTasks", upcomingTasks);

            // Get due flashcards
            List<Flashcard> dueFlashcards = flashcardService.getDueFlashcards(user.getId());
            summary.put("dueFlashcards", dueFlashcards.size());

            // Get recent quiz attempts
            List<QuizAttempt> recentAttempts = quizService.getUserAttempts(user.getId()).stream()
                    .limit(5)
                    .collect(java.util.stream.Collectors.toList());
            summary.put("recentAttempts", recentAttempts);

            summary.put("success", true);
            return ResponseEntity.ok(summary);
        } catch (Exception e) {
            summary.put("success", false);
            summary.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(summary);
        }
    }
}
