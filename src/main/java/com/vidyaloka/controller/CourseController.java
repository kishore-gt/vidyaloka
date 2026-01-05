package com.vidyaloka.controller;

import com.vidyaloka.model.Course;
import com.vidyaloka.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public String listCourses(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            Model model) {
        
        try {
            List<Course> courses;
            if (search != null && !search.isEmpty()) {
                try {
                    courses = courseService.searchCourses(search);
                    if (courses == null) {
                        courses = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    courses = new java.util.ArrayList<>();
                }
            } else if (category != null && !category.isEmpty()) {
                try {
                    courses = courseService.getCoursesByCategory(category);
                    if (courses == null) {
                        courses = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    courses = new java.util.ArrayList<>();
                }
            } else {
                try {
                    courses = courseService.getAllCourses();
                    if (courses == null) {
                        courses = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    courses = new java.util.ArrayList<>();
                }
            }
            
            model.addAttribute("courses", courses);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories",
                    List.of("Engineering", "MBA", "Medical", "Design", "Law", "Science", "Arts", "Commerce"));
            return "courses";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(CourseController.class).error("Error loading courses: {}", e.getMessage(), e);
            model.addAttribute("courses", new java.util.ArrayList<>());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories",
                    List.of("Engineering", "MBA", "Medical", "Design", "Law", "Science", "Arts", "Commerce"));
            return "courses";
        }
    }

    @GetMapping("/{id}")
    public String courseDetail(@PathVariable Long id, Model model) {
        try {
            return courseService.getCourseById(id)
                    .map(course -> {
                        model.addAttribute("course", course);
                        return "course-detail";
                    })
                    .orElse("redirect:/courses");
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(CourseController.class).error("Error loading course detail: {}", e.getMessage(), e);
            return "redirect:/courses";
        }
    }
}
