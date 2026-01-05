package com.vidyaloka.controller;

import com.vidyaloka.service.CourseService;
import com.vidyaloka.repository.EnrollmentRepository;
import com.vidyaloka.service.UserService;
import com.vidyaloka.model.Enrollment;
import com.vidyaloka.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/online-courses")
public class OnlineCourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listCourses(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            Model model) {
        
        try {
            List<String> categories = Arrays.asList(
                    "Data Science", "Artificial Intelligence", "Machine Learning",
                    "Cloud Computing", "AWS Certification", "Python",
                    "Cybersecurity", "Digital Marketing", "Web Development",
                    "Mobile Development", "Blockchain", "DevOps");

            model.addAttribute("categories", categories);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            
            try {
                var featuredCourses = courseService.getFeaturedCourses();
                model.addAttribute("featuredCourses", featuredCourses != null ? featuredCourses : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("featuredCourses", new java.util.ArrayList<>());
            }
            
            try {
                var allCourses = courseService.getAllCourses();
                model.addAttribute("allCourses", allCourses != null ? allCourses : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("allCourses", new java.util.ArrayList<>());
            }
            
            return "online-courses/index";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(OnlineCourseController.class).error("Error loading online courses: {}", e.getMessage(), e);
            model.addAttribute("categories", Arrays.asList("Data Science", "Artificial Intelligence", "Machine Learning",
                    "Cloud Computing", "AWS Certification", "Python", "Cybersecurity", "Digital Marketing", "Web Development",
                    "Mobile Development", "Blockchain", "DevOps"));
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            model.addAttribute("featuredCourses", new java.util.ArrayList<>());
            model.addAttribute("allCourses", new java.util.ArrayList<>());
            return "online-courses/index";
        }
    }

    @GetMapping("/all")
    public String allCourses(
            @RequestParam(required = false) String search,
            Model model) {
        try {
            if (search != null && !search.isEmpty()) {
                try {
                    var courses = courseService.searchCourses(search);
                    model.addAttribute("courses", courses != null ? courses : new java.util.ArrayList<>());
                } catch (Exception e) {
                    model.addAttribute("courses", new java.util.ArrayList<>());
                }
            } else {
                try {
                    var courses = courseService.getAllCourses();
                    model.addAttribute("courses", courses != null ? courses : new java.util.ArrayList<>());
                } catch (Exception e) {
                    model.addAttribute("courses", new java.util.ArrayList<>());
                }
            }
            return "online-courses/all-courses";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(OnlineCourseController.class).error("Error loading all courses: {}", e.getMessage(), e);
            model.addAttribute("courses", new java.util.ArrayList<>());
            return "online-courses/all-courses";
        }
    }

    @GetMapping("/{id}/payment")
    public String paymentPage(@PathVariable Long id, Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }
        return courseService.getCourseById(id).map(course -> {
            model.addAttribute("course", course);
            return "online-courses/payment";
        }).orElse("redirect:/online-courses");
    }

    @PostMapping("/{id}/process-payment")
    public String processPayment(@PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        return courseService.getCourseById(id).map(course -> {
            User user = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (enrollmentRepository.findByUserAndCourse(user, course).isPresent()) {
                redirectAttributes.addFlashAttribute("error", "You are already enrolled in this course.");
            } else {
                Enrollment enrollment = new Enrollment(user, course,
                        course.getFees());
                enrollmentRepository.save(enrollment);
                redirectAttributes.addFlashAttribute("success",
                        "Payment Successful! You are now enrolled in " + course.getName());
            }
            return "redirect:/online-courses/{id}";
        }).orElse("redirect:/online-courses");
    }

    // Deprecated direct enroll method - kept for backward compatibility if needed
    @PostMapping("/{id}/enroll")
    public String enrollInCourse(@PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        return courseService.getCourseById(id).map(course -> {
            User user = userService.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (enrollmentRepository.findByUserAndCourse(user, course).isPresent()) {
                redirectAttributes.addFlashAttribute("error", "You are already enrolled in this course.");
            } else {
                Enrollment enrollment = new Enrollment(user, course,
                        course.getFees());
                enrollmentRepository.save(enrollment);
                redirectAttributes.addFlashAttribute("success", "Successfully enrolled in " + course.getName() + "!");
            }
            return "redirect:/online-courses/{id}";
        }).orElse("redirect:/online-courses");
    }

    @GetMapping("/free")
    public String freeCourses(Model model) {
        return "online-courses/free-courses";
    }

    @GetMapping("/government")
    public String governmentCourses(Model model) {
        return "online-courses/government-courses";
    }

    @GetMapping("/{id}")
    public String courseDetail(@PathVariable Long id, Model model, Authentication authentication) {
        return courseService.getCourseById(id)
                .map(course -> {
                    model.addAttribute("course", course);
                    boolean isEnrolled = false;
                    if (authentication != null && authentication.isAuthenticated()) {
                        String username = authentication.getName();
                        isEnrolled = userService.findByUsername(username)
                                .map(user -> enrollmentRepository.findByUserAndCourse(user, course).isPresent())
                                .orElse(false);
                    }
                    model.addAttribute("isEnrolled", isEnrolled);
                    return "online-courses/course-detail";
                })
                .orElse("redirect:/online-courses");
    }

    @GetMapping("/my-courses")
    public String myCourses(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            userService.findByUsername(authentication.getName()).ifPresent(user -> {
                List<Enrollment> enrollments = enrollmentRepository.findByUser(user);
                model.addAttribute("enrollments", enrollments);
            });
            return "online-courses/my-courses";
        }
        return "redirect:/login";
    }
}
