package com.vidyaloka.controller;

import com.vidyaloka.model.Answer;
import com.vidyaloka.model.Question;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.UserRepository;
import com.vidyaloka.service.AnswerService;
import com.vidyaloka.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/qa-forum")
public class QAController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private AnswerService answerService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String listQuestions(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            Model model) {
        
        try {
            List<Question> questions;
            if (search != null && !search.isEmpty()) {
                try {
                    questions = questionService.searchQuestions(search);
                    if (questions == null) {
                        questions = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    questions = new java.util.ArrayList<>();
                }
            } else if (category != null && !category.isEmpty()) {
                try {
                    Question.QuestionCategory questionCategory = Question.QuestionCategory.valueOf(category.toUpperCase());
                    questions = questionService.getQuestionsByCategory(questionCategory);
                    if (questions == null) {
                        questions = new java.util.ArrayList<>();
                    }
                } catch (IllegalArgumentException e) {
                    questions = questionService.getAllQuestions();
                    if (questions == null) {
                        questions = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    questions = new java.util.ArrayList<>();
                }
            } else {
                try {
                    questions = questionService.getAllQuestions();
                    if (questions == null) {
                        questions = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    questions = new java.util.ArrayList<>();
                }
            }

            model.addAttribute("questions", questions);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", Question.QuestionCategory.values());
            return "qa-forum";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(QAController.class).error("Error loading questions: {}", e.getMessage(), e);
            model.addAttribute("questions", new java.util.ArrayList<>());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", Question.QuestionCategory.values());
            return "qa-forum";
        }
    }

    @GetMapping("/{id}")
    public String questionDetail(@PathVariable Long id, Model model) {
        try {
            return questionService.getQuestionById(id)
                    .map(question -> {
                        try {
                            questionService.incrementViewCount(id);
                        } catch (Exception e) {
                            // Ignore view count errors
                        }
                        try {
                            List<Answer> answers = answerService.getAnswersByQuestion(id);
                            model.addAttribute("answers", answers != null ? answers : new java.util.ArrayList<>());
                        } catch (Exception e) {
                            model.addAttribute("answers", new java.util.ArrayList<>());
                        }
                        model.addAttribute("question", question);
                        return "question-detail";
                    })
                    .orElse("redirect:/qa-forum");
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(QAController.class).error("Error loading question detail: {}", e.getMessage(), e);
            return "redirect:/qa-forum";
        }
    }

    @PostMapping("/{id}/answer")
    public String submitAnswer(@PathVariable Long id,
            @RequestParam String content,
            @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            Question question = questionService.getQuestionById(id)
                    .orElseThrow(() -> new RuntimeException("Question not found"));

            User user = userRepository.findByUsername(userDetails.getUsername())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Restrict answering to ADMIN and INSTITUTION roles only
            if (user.getRole() != User.Role.ADMIN && user.getRole() != User.Role.INSTITUTION) {
                // Optionally add a flash attribute for error message, but for now just redirect
                return "redirect:/qa-forum/" + id + "?error=Unauthorized";
            }

            Answer answer = new Answer();
            answer.setContent(content);
            answer.setAnsweredBy(user);
            answer.setAnsweredDate(LocalDateTime.now());
            answer.setQuestion(question);
            answer.setUpvotes(0);
            answer.setIsAccepted(false);

            answerService.saveAnswer(answer);
        }
        return "redirect:/qa-forum/" + id;
    }

    @PostMapping("/answer/{answerId}/upvote")
    public String upvoteAnswer(@PathVariable Long answerId,
            @RequestParam Long questionId) {
        answerService.upvoteAnswer(answerId);
        return "redirect:/qa-forum/" + questionId;
    }

    @PostMapping("/answer/{answerId}/accept")
    public String acceptAnswer(@PathVariable Long answerId,
            @RequestParam Long questionId,
            @AuthenticationPrincipal UserDetails userDetails) {
        Question question = questionService.getQuestionById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        // Only question asker can accept answer
        if (userDetails != null && question.getAskedBy().getUsername().equals(userDetails.getUsername())) {
            answerService.acceptAnswer(answerId);
        }
        return "redirect:/qa-forum/" + questionId;
    }

    @PostMapping("/ask")
    public String submitQuestion(@RequestParam String title,
            @RequestParam String content,
            @RequestParam String category,
            @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            User user = userRepository.findByUsername(userDetails.getUsername())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Question question = new Question();
            question.setTitle(title);
            question.setContent(content);
            question.setCategory(Question.QuestionCategory.valueOf(category));
            question.setAskedBy(user);
            question.setAskedDate(LocalDateTime.now());
            question.setUpvotes(0);
            question.setViewCount(0);

            questionService.saveQuestion(question);
        }
        return "redirect:/qa-forum";
    }
}
