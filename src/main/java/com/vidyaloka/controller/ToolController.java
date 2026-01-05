package com.vidyaloka.controller;

import com.vidyaloka.model.Institution;
import com.vidyaloka.service.InstitutionService;
import com.vidyaloka.service.PredictorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class ToolController {

    @Autowired
    private InstitutionService institutionService;

    @Autowired
    private PredictorService predictorService;

    @GetMapping("/compare-colleges")
    public String compareColleges(@RequestParam(required = false) List<Long> ids, Model model) {
        try {
            if (ids != null && !ids.isEmpty()) {
                List<Institution> institutions = new ArrayList<>();
                for (Long id : ids) {
                    try {
                        institutionService.getInstitutionById(id).ifPresent(institutions::add);
                    } catch (Exception e) {
                        // Ignore individual institution fetch errors
                    }
                }
                model.addAttribute("institutions", institutions);
            } else {
                model.addAttribute("institutions", new ArrayList<>());
            }
            // Add all institutions for selection dropdown
            try {
                var allInstitutions = institutionService.getAllInstitutions();
                model.addAttribute("allInstitutions", allInstitutions != null ? allInstitutions : new ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("allInstitutions", new ArrayList<>());
            }
            return "compare-colleges";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ToolController.class).error("Error loading compare colleges: {}", e.getMessage(), e);
            model.addAttribute("institutions", new ArrayList<>());
            model.addAttribute("allInstitutions", new ArrayList<>());
            return "compare-colleges";
        }
    }

    @GetMapping("/college-predictor")
    public String collegePredictor(
            @RequestParam(required = false) String category,
            Model model) {
        model.addAttribute("category", category);
        model.addAttribute("categories", List.of("Engineering", "Medical", "MBA", "Law", "Design"));
        return "college-predictor";
    }

    @PostMapping("/college-predictor")
    public String predictColleges(
            @RequestParam String exam, 
            @RequestParam Double score,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String studentCategory,
            Model model) {
        
        List<Institution> predictedColleges;
        Map<String, Object> categorized;

        if (category == null || category.isEmpty()) {
            category = "Engineering"; // Default
        }

        switch (category.toLowerCase()) {
            case "engineering":
            case "b.tech":
            case "m.tech":
                predictedColleges = predictorService.predictEngineeringColleges(exam, score, studentCategory);
                break;
            case "medical":
            case "mbbs":
                predictedColleges = predictorService.predictMedicalColleges(exam, score, studentCategory);
                break;
            case "mba":
                predictedColleges = predictorService.predictMBAColleges(exam, score, studentCategory);
                break;
            case "law":
                predictedColleges = predictorService.predictLawColleges(exam, score, studentCategory);
                break;
            case "design":
                predictedColleges = predictorService.predictDesignColleges(exam, score, studentCategory);
                break;
            default:
                predictedColleges = predictorService.predictEngineeringColleges(exam, score, studentCategory);
        }

        categorized = predictorService.categorizePredictions(predictedColleges, score);

        model.addAttribute("predictedColleges", predictedColleges);
        model.addAttribute("categorized", categorized);
        model.addAttribute("exam", exam);
        model.addAttribute("score", score);
        model.addAttribute("category", category);
        model.addAttribute("studentCategory", studentCategory);
        return "college-predictor";
    }

    // Note: Category-specific routes like /mba/college-predictor, /engineering/college-predictor
    // are now handled by CategoryController which redirects to /college-predictor?category=...
    // This avoids route conflicts and keeps the main predictor logic centralized here.
}
