package com.vidyaloka.controller;

import com.vidyaloka.service.ArticleService;
import com.vidyaloka.service.CourseService;
import com.vidyaloka.service.ExamService;
import com.vidyaloka.service.InstitutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SearchController {

    @Autowired
    private InstitutionService institutionService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private ExamService examService;

    @Autowired
    private ArticleService articleService;

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String q, Model model) {
        try {
            if (q != null && !q.trim().isEmpty()) {
                try {
                    var institutions = institutionService.searchInstitutions(q);
                    model.addAttribute("institutions", institutions != null ? institutions : new java.util.ArrayList<>());
                } catch (Exception e) {
                    model.addAttribute("institutions", new java.util.ArrayList<>());
                }
                
                try {
                    var courses = courseService.searchCourses(q);
                    model.addAttribute("courses", courses != null ? courses : new java.util.ArrayList<>());
                } catch (Exception e) {
                    model.addAttribute("courses", new java.util.ArrayList<>());
                }
                
                try {
                    var exams = examService.searchExams(q);
                    model.addAttribute("exams", exams != null ? exams : new java.util.ArrayList<>());
                } catch (Exception e) {
                    model.addAttribute("exams", new java.util.ArrayList<>());
                }
                
                try {
                    var articles = articleService.searchArticles(q);
                    model.addAttribute("articles", articles != null ? articles : new java.util.ArrayList<>());
                } catch (Exception e) {
                    model.addAttribute("articles", new java.util.ArrayList<>());
                }
                
                model.addAttribute("query", q);
            } else {
                model.addAttribute("institutions", new java.util.ArrayList<>());
                model.addAttribute("courses", new java.util.ArrayList<>());
                model.addAttribute("exams", new java.util.ArrayList<>());
                model.addAttribute("articles", new java.util.ArrayList<>());
            }
            return "search";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(SearchController.class).error("Error performing search: {}", e.getMessage(), e);
            model.addAttribute("institutions", new java.util.ArrayList<>());
            model.addAttribute("courses", new java.util.ArrayList<>());
            model.addAttribute("exams", new java.util.ArrayList<>());
            model.addAttribute("articles", new java.util.ArrayList<>());
            model.addAttribute("query", q);
            return "search";
        }
    }
}
