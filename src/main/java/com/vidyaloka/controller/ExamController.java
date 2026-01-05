package com.vidyaloka.controller;

import com.vidyaloka.model.Exam;
import com.vidyaloka.model.Exam.ExamCategory;
import com.vidyaloka.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/exams")
public class ExamController {

    @Autowired
    private ExamService examService;

    @GetMapping
    public String listExams(@RequestParam(required = false) String category, Model model) {
        try {
            List<Exam> exams;

            if (category != null && !category.isEmpty()) {
                try {
                    ExamCategory examCategory = ExamCategory.valueOf(category.toUpperCase());
                    exams = examService.getExamsByCategory(examCategory);
                    if (exams == null) {
                        exams = new java.util.ArrayList<>();
                    }
                } catch (IllegalArgumentException e) {
                    exams = examService.getAllExams();
                    if (exams == null) {
                        exams = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    exams = new java.util.ArrayList<>();
                }
            } else {
                try {
                    exams = examService.getAllExams();
                    if (exams == null) {
                        exams = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    exams = new java.util.ArrayList<>();
                }
            }

            model.addAttribute("exams", exams);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("categories", ExamCategory.values());
            return "exams";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ExamController.class).error("Error loading exams: {}", e.getMessage(), e);
            model.addAttribute("exams", new java.util.ArrayList<>());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("categories", ExamCategory.values());
            return "exams";
        }
    }

    @GetMapping("/{id}")
    public String examDetail(@PathVariable Long id, Model model) {
        try {
            return examService.getExamById(id)
                    .map(exam -> {
                        model.addAttribute("exam", exam);
                        return "exam-detail";
                    })
                    .orElse("redirect:/exams");
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ExamController.class).error("Error loading exam detail: {}", e.getMessage(), e);
            return "redirect:/exams";
        }
    }

    @GetMapping("/upcoming")
    public String upcomingExams(Model model) {
        try {
            List<Exam> exams = examService.getUpcomingExams();
            model.addAttribute("exams", exams != null ? exams : new java.util.ArrayList<>());
            model.addAttribute("pageTitle", "Upcoming Exams");
            return "exams";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ExamController.class).error("Error loading upcoming exams: {}", e.getMessage(), e);
            model.addAttribute("exams", new java.util.ArrayList<>());
            model.addAttribute("pageTitle", "Upcoming Exams");
            return "exams";
        }
    }

    @GetMapping("/search")
    public String searchExams(@RequestParam String q, Model model) {
        try {
            List<Exam> exams = examService.searchExams(q);
            model.addAttribute("exams", exams != null ? exams : new java.util.ArrayList<>());
            model.addAttribute("searchQuery", q);
            return "exams";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ExamController.class).error("Error searching exams: {}", e.getMessage(), e);
            model.addAttribute("exams", new java.util.ArrayList<>());
            model.addAttribute("searchQuery", q);
            return "exams";
        }
    }
}
