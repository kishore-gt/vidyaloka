package com.vidyaloka.controller;

import com.vidyaloka.model.Institution.InstitutionType;
import com.vidyaloka.service.InstitutionService;
import com.vidyaloka.service.CourseService;
import com.vidyaloka.service.ReviewService;
import com.vidyaloka.service.NurserySchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/institutions")
public class InstitutionController {

    @Autowired
    private InstitutionService institutionService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private NurserySchoolService nurserySchoolService;

    @GetMapping
    public String listInstitutions(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean schoolLevel,
            @RequestParam(required = false) String gradeLevel,
            @RequestParam(required = false) String board,
            Model model) {
        
        try {
            java.util.List<com.vidyaloka.model.Institution> institutions = institutionService.getAllInstitutions();
            if (institutions == null) {
                institutions = new java.util.ArrayList<>();
            }
            String pageTitle = "Top Colleges in India";

            if (search != null && !search.isEmpty()) {
                try {
                    institutions = institutionService.searchInstitutions(search);
                    if (institutions == null) {
                        institutions = new java.util.ArrayList<>();
                    }
                    pageTitle = "Search Results for \"" + search + "\"";
                } catch (Exception e) {
                    institutions = new java.util.ArrayList<>();
                }
            } else if (schoolLevel != null && schoolLevel) {
                // Filter for 1st - 12th Class (Schools)
                institutions = institutions.stream()
                        .filter(inst -> inst != null && isSchool(inst, "1-12"))
                        .collect(java.util.stream.Collectors.toList());
                pageTitle = "Schools (1st - 12th Class)";
                model.addAttribute("selectedSchoolLevel", true);
            } else if (gradeLevel != null && !gradeLevel.isEmpty()) {
                if (gradeLevel.equals("1-10")) {
                    institutions = institutions.stream()
                            .filter(inst -> inst != null && isSchool(inst, "1-10"))
                            .collect(java.util.stream.Collectors.toList());
                    pageTitle = "Schools (1st - 10th Class)";
                } else if (gradeLevel.equals("11-12")) {
                    institutions = institutions.stream()
                            .filter(inst -> inst != null && hasType(inst, InstitutionType.HIGHER_SECONDARY_SCHOOL))
                            .collect(java.util.stream.Collectors.toList());
                    pageTitle = "Schools (11th - 12th Class)";
                }
                model.addAttribute("selectedGradeLevel", gradeLevel);
            } else if (type != null && !type.isEmpty()) {
                try {
                    InstitutionType institutionType = InstitutionType.valueOf(type);
                    institutions = institutions.stream()
                            .filter(inst -> inst != null && hasType(inst, institutionType))
                            .collect(java.util.stream.Collectors.toList());

                    String typeName = type.replace("_", " ").toLowerCase();
                    typeName = typeName.substring(0, 1).toUpperCase() + typeName.substring(1);
                    // Handle pluralization roughly or just append 's' (or use specific cases)
                    if (typeName.endsWith("y")) {
                        typeName = typeName.substring(0, typeName.length() - 1) + "ies";
                    } else {
                        typeName += "s";
                    }
                    pageTitle = "Top " + typeName + " in India";

                } catch (IllegalArgumentException e) {
                    // Ignore invalid type
                }
            }

            if (category != null && !category.isEmpty()) {
                // Filter institutions that have the category explicitly set OR have matching
                // courses
                final String cat = category.trim().toUpperCase();
                institutions = institutions.stream()
                        .filter(inst -> {
                            if (inst == null) return false;
                            try {
                                // Check explicit categories
                                boolean matchExplicit = inst.getCategories() != null && 
                                        inst.getCategories().stream()
                                                .anyMatch(c -> c != null && c.name().equalsIgnoreCase(cat));

                                // Check courses (fallback/legacy)
                                boolean matchCourse = inst.getCourses() != null && 
                                        inst.getCourses().stream()
                                                .anyMatch(c -> {
                                                    if (c == null) return false;
                                                    return (c.getCategory() != null && c.getCategory().name().equalsIgnoreCase(cat)) ||
                                                           (c.getName() != null && c.getName().toUpperCase().contains(cat));
                                                });

                                return matchExplicit || matchCourse;
                            } catch (Exception e) {
                                return false;
                            }
                        })
                        .distinct()
                        .collect(java.util.stream.Collectors.toList());
                model.addAttribute("selectedCategory", category);
                pageTitle = "Top " + category + " Colleges in India";
            }

            if (board != null && !board.isEmpty()) {
                institutions = institutions.stream()
                        .filter(inst -> inst != null && inst.getBoard() != null && inst.getBoard().equalsIgnoreCase(board))
                        .collect(java.util.stream.Collectors.toList());
                model.addAttribute("selectedBoard", board);
            }

            model.addAttribute("pageTitle", pageTitle);
            model.addAttribute("institutions", institutions);
            return "institutions";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(InstitutionController.class).error("Error loading institutions: {}", e.getMessage(), e);
            model.addAttribute("pageTitle", "Top Colleges in India");
            model.addAttribute("institutions", new java.util.ArrayList<>());
            model.addAttribute("error", "Failed to load institutions. Please try again later.");
            return "institutions";
        }
    }

    @Autowired
    private com.vidyaloka.service.SchoolService schoolService;

    @GetMapping("/{id}")
    public String getInstitutionDetail(@PathVariable Long id, Model model) {
        try {
            var institutionOpt = institutionService.getInstitutionById(id);
            if (institutionOpt.isEmpty()) {
                return "redirect:/institutions";
            }

            var institution = institutionOpt.get();
            model.addAttribute("institution", institution);
            
            try {
                var courses = courseService.getCoursesByInstitution(id);
                model.addAttribute("courses", courses != null ? courses : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("courses", new java.util.ArrayList<>());
            }
            
            try {
                var reviews = reviewService.getReviewsByInstitution(id);
                model.addAttribute("reviews", reviews != null ? reviews : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("reviews", new java.util.ArrayList<>());
            }

            // Add nursery school details if it's a nursery school
            if (institution.getType() == InstitutionType.NURSERY_SCHOOL ||
                    institution.getType() == InstitutionType.PRE_PRIMARY_SCHOOL ||
                    institution.getType() == InstitutionType.PRIMARY_SCHOOL) {
                try {
                    nurserySchoolService.getNurserySchoolByInstitutionId(id)
                            .ifPresent(nurserySchool -> model.addAttribute("nurserySchool", nurserySchool));
                } catch (Exception e) {
                    // Ignore nursery school fetch errors
                }
            }

            // Add school details if applicable (for stats view)
            if (institution.getType() != null &&
                    institution.getType() != InstitutionType.NURSERY_SCHOOL &&
                    institution.getType() != InstitutionType.PRE_PRIMARY_SCHOOL &&
                    institution.getType().toString().contains("SCHOOL")) {
                try {
                    schoolService.getSchoolByInstitutionId(id)
                            .ifPresent(school -> model.addAttribute("school", school));
                } catch (Exception e) {
                    // Ignore school fetch errors
                }
            }

            return "institution-detail";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(InstitutionController.class).error("Error loading institution detail: {}", e.getMessage(), e);
            return "redirect:/institutions";
        }
    }

    private boolean hasType(com.vidyaloka.model.Institution inst, InstitutionType type) {
        if (inst == null || type == null) return false;
        if (inst.getType() == type)
            return true;
        if (inst.getTypes() != null && inst.getTypes().contains(type))
            return true;
        return false;
    }

    private boolean isSchool(com.vidyaloka.model.Institution inst, String range) {
        if (inst == null || range == null) return false;
        // "1-12" or "1-10"
        boolean s1 = hasType(inst, InstitutionType.PRIMARY_SCHOOL);
        boolean s2 = hasType(inst, InstitutionType.MIDDLE_SCHOOL);
        boolean s3 = hasType(inst, InstitutionType.SECONDARY_SCHOOL);
        boolean s4 = hasType(inst, InstitutionType.HIGH_SCHOOL);
        boolean s5 = hasType(inst, InstitutionType.SCHOOL);
        boolean s6 = hasType(inst, InstitutionType.HIGHER_SECONDARY_SCHOOL);

        if (range.equals("1-10"))
            return s1 || s2 || s3 || s4 || s5;
        if (range.equals("1-12"))
            return s1 || s2 || s3 || s4 || s5 || s6;
        return false;
    }
}
