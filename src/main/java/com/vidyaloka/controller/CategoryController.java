package com.vidyaloka.controller;

import com.vidyaloka.service.InstitutionService;
import com.vidyaloka.service.ExamService;
import com.vidyaloka.service.CourseService;
import com.vidyaloka.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.stream.Collectors;

/**
 * Controller to handle category-specific routes from footer and navigation
 */
@Controller
public class CategoryController {

    @Autowired
    private InstitutionService institutionService;

    @Autowired
    private ExamService examService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private ArticleService articleService;

    // ==================== MBA Routes ====================

    @GetMapping("/mba-masters-of-business-administration-chp")
    public String mbaHome(Model model) {
        try {
            model.addAttribute("category", "MBA");
            model.addAttribute("institutions", institutionService.getAllInstitutions().stream()
                    .filter(inst -> inst != null && inst.getCategories() != null && 
                            inst.getCategories().stream().anyMatch(c -> c != null && c.name().equals("MBA")))
                    .limit(20)
                    .collect(Collectors.toList()));
            model.addAttribute("exams", examService.getAllExams().stream()
                    .filter(exam -> exam != null && exam.getCategory() != null && 
                            exam.getCategory().name().contains("MBA"))
                    .limit(10)
                    .collect(Collectors.toList()));
            return "category/mba";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(CategoryController.class).error("Error loading MBA page: {}", e.getMessage(), e);
            return "redirect:/institutions?category=MBA";
        }
    }

    @GetMapping("/mba/ranking/top-mba-colleges-in-india")
    public String topMbaColleges(Model model) {
        return "redirect:/rankings?category=MBA";
    }

    @GetMapping("/mba/colleges/mba-colleges-india")
    public String mbaColleges(Model model) {
        return "redirect:/institutions?category=MBA";
    }

    @GetMapping("/mba/exams-pc-101")
    public String mbaExams(Model model) {
        return "redirect:/exams?category=MBA";
    }

    @GetMapping("/mba/cat-exam")
    public String catExam(Model model) {
        try {
            var exam = examService.getAllExams().stream()
                    .filter(e -> e != null && e.getName() != null && e.getName().toUpperCase().contains("CAT"))
                    .findFirst();
            if (exam.isPresent()) {
                return "redirect:/exams/" + exam.get().getId();
            }
            return "redirect:/exams?search=CAT";
        } catch (Exception e) {
            return "redirect:/exams?search=CAT";
        }
    }

    @GetMapping("/mba/mat-exam")
    public String matExam(Model model) {
        try {
            var exam = examService.getAllExams().stream()
                    .filter(e -> e != null && e.getName() != null && e.getName().toUpperCase().contains("MAT"))
                    .findFirst();
            if (exam.isPresent()) {
                return "redirect:/exams/" + exam.get().getId();
            }
            return "redirect:/exams?search=MAT";
        } catch (Exception e) {
            return "redirect:/exams?search=MAT";
        }
    }

    @GetMapping("/online-mba-chp")
    public String onlineMba(Model model) {
        return "redirect:/online-courses?category=MBA";
    }

    @GetMapping("/mba/college-predictor")
    public String mbaCollegePredictor(Model model) {
        return "redirect:/college-predictor?category=MBA";
    }

    // ==================== Engineering Routes ====================

    @GetMapping("/engineering-chp")
    public String engineeringHome(Model model) {
        try {
            model.addAttribute("category", "Engineering");
            model.addAttribute("institutions", institutionService.getAllInstitutions().stream()
                    .filter(inst -> inst != null && inst.getCategories() != null && 
                            inst.getCategories().stream().anyMatch(c -> c != null && c.name().equals("ENGINEERING")))
                    .limit(20)
                    .collect(Collectors.toList()));
            model.addAttribute("exams", examService.getAllExams().stream()
                    .filter(exam -> exam != null && exam.getCategory() != null && 
                            exam.getCategory().name().contains("ENGINEERING"))
                    .limit(10)
                    .collect(Collectors.toList()));
            return "category/engineering";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(CategoryController.class).error("Error loading Engineering page: {}", e.getMessage(), e);
            return "redirect:/institutions?category=Engineering";
        }
    }

    @GetMapping("/b-tech/ranking/top-engineering-colleges-in-india")
    public String topEngineeringColleges(Model model) {
        return "redirect:/rankings?category=Engineering";
    }

    @GetMapping("/engineering/colleges/colleges-india")
    public String engineeringColleges(Model model) {
        return "redirect:/institutions?category=Engineering";
    }

    @GetMapping("/engineering/exams-st-2")
    public String engineeringExams(Model model) {
        return "redirect:/exams?category=Engineering";
    }

    @GetMapping("/engineering/jee-main-exam")
    public String jeeMainExam(Model model) {
        try {
            var exam = examService.getAllExams().stream()
                    .filter(e -> e != null && e.getName() != null && e.getName().toUpperCase().contains("JEE MAIN"))
                    .findFirst();
            if (exam.isPresent()) {
                return "redirect:/exams/" + exam.get().getId();
            }
            return "redirect:/exams?search=JEE Main";
        } catch (Exception e) {
            return "redirect:/exams?search=JEE Main";
        }
    }

    @GetMapping("/engineering/jee-advanced-exam")
    public String jeeAdvancedExam(Model model) {
        try {
            var exam = examService.getAllExams().stream()
                    .filter(e -> e != null && e.getName() != null && e.getName().toUpperCase().contains("JEE ADVANCED"))
                    .findFirst();
            if (exam.isPresent()) {
                return "redirect:/exams/" + exam.get().getId();
            }
            return "redirect:/exams?search=JEE Advanced";
        } catch (Exception e) {
            return "redirect:/exams?search=JEE Advanced";
        }
    }

    @GetMapping("/engineering/college-predictor")
    public String engineeringCollegePredictor(Model model) {
        return "redirect:/college-predictor?category=Engineering";
    }

    // ==================== Medicine Routes ====================

    @GetMapping("/medicine-health-sciences/neet-exam")
    public String neetUgExam(Model model) {
        try {
            var exam = examService.getAllExams().stream()
                    .filter(e -> e != null && e.getName() != null && e.getName().toUpperCase().contains("NEET"))
                    .findFirst();
            if (exam.isPresent()) {
                return "redirect:/exams/" + exam.get().getId();
            }
            return "redirect:/exams?search=NEET";
        } catch (Exception e) {
            return "redirect:/exams?search=NEET";
        }
    }

    @GetMapping("/medicine-health-sciences/neet-pg-exam")
    public String neetPgExam(Model model) {
        return "redirect:/exams?search=NEET PG";
    }

    @GetMapping("/medicine-health-sciences/ranking/top-medical-colleges-in-india")
    public String topMedicalColleges(Model model) {
        return "redirect:/rankings?category=Medical";
    }

    @GetMapping("/medicine-health-sciences/colleges/colleges-india")
    public String medicalColleges(Model model) {
        return "redirect:/institutions?category=Medical";
    }

    @GetMapping("/medicine-health-sciences/exams-st-18")
    public String medicalExams(Model model) {
        return "redirect:/exams?category=Medical";
    }

    // ==================== Other Courses Routes ====================

    @GetMapping("/b-com-chp")
    public String bComHome(Model model) {
        return "redirect:/courses?category=B.Com";
    }

    @GetMapping("/b-sc-chp")
    public String bScHome(Model model) {
        return "redirect:/courses?category=B.Sc";
    }

    @GetMapping("/bba-bachelor-of-business-administration-chp")
    public String bbaHome(Model model) {
        return "redirect:/courses?category=BBA";
    }

    @GetMapping("/accounting-commerce/chartered-accountancy-chp")
    public String caHome(Model model) {
        return "redirect:/courses?category=CA";
    }

    @GetMapping("/law-chp")
    public String lawHome(Model model) {
        return "redirect:/courses?category=Law";
    }

    @GetMapping("/mbbs-chp")
    public String mbbsHome(Model model) {
        return "redirect:/courses?category=MBBS";
    }

    // ==================== Resources Routes ====================

    @GetMapping("/careers")
    public String careers(Model model) {
        try {
            model.addAttribute("articles", articleService.getAllArticles().stream()
                    .filter(a -> a != null && a.getCategory() != null && 
                            (a.getCategory().name().contains("CAREER") || a.getTitle() != null && a.getTitle().toUpperCase().contains("CAREER")))
                    .limit(20)
                    .collect(Collectors.toList()));
            return "resources/careers";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(CategoryController.class).error("Error loading careers page: {}", e.getMessage(), e);
            return "redirect:/articles";
        }
    }

    @GetMapping("/courses-after-12th")
    public String coursesAfter12th(Model model) {
        try {
            model.addAttribute("courses", courseService.getAllCourses());
            return "resources/courses-after-12th";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(CategoryController.class).error("Error loading courses after 12th: {}", e.getMessage(), e);
            return "redirect:/courses";
        }
    }

    @GetMapping("/qa-forum/questions")
    public String askQuestion(Model model) {
        return "redirect:/qa-forum";
    }

    @GetMapping("/college-review-rating-form")
    public String writeReview(Model model) {
        return "redirect:/institutions";
    }

    @GetMapping("/articles-all")
    public String allArticles(Model model) {
        return "redirect:/articles";
    }

    @GetMapping("/resources/college-comparison")
    public String compareColleges(Model model) {
        return "redirect:/compare-colleges";
    }

    // ==================== Study Abroad Exam Routes ====================
    // Note: These routes are handled directly by StudyAbroadController via /study-abroad/exams/{examName}
    // No need to add them here as they will be handled by the existing controller
}

