package com.vidyaloka.controller;

import com.vidyaloka.model.Scholarship;
import com.vidyaloka.service.ScholarshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/scholarships")
public class ScholarshipController {

    @Autowired
    private ScholarshipService scholarshipService;

    @GetMapping
    public String listScholarships(
            @RequestParam(required = false) String type,
            Model model) {
        
        try {
            List<Scholarship> scholarships;
            if (type != null && !type.isEmpty()) {
                try {
                    Scholarship.ScholarshipType scholarshipType = Scholarship.ScholarshipType.valueOf(type.toUpperCase());
                    scholarships = scholarshipService.getScholarshipsByType(scholarshipType);
                    if (scholarships == null) {
                        scholarships = new java.util.ArrayList<>();
                    }
                } catch (IllegalArgumentException e) {
                    scholarships = scholarshipService.getActiveScholarships();
                    if (scholarships == null) {
                        scholarships = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    scholarships = new java.util.ArrayList<>();
                }
            } else {
                try {
                    scholarships = scholarshipService.getActiveScholarships();
                    if (scholarships == null) {
                        scholarships = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    scholarships = new java.util.ArrayList<>();
                }
            }

            model.addAttribute("scholarships", scholarships);
            model.addAttribute("selectedType", type);
            model.addAttribute("types", Scholarship.ScholarshipType.values());
            return "scholarships";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ScholarshipController.class).error("Error loading scholarships: {}", e.getMessage(), e);
            model.addAttribute("scholarships", new java.util.ArrayList<>());
            model.addAttribute("selectedType", type);
            model.addAttribute("types", Scholarship.ScholarshipType.values());
            return "scholarships";
        }
    }

    @GetMapping("/{id}")
    public String getScholarshipDetail(@org.springframework.web.bind.annotation.PathVariable Long id, Model model) {
        try {
            java.util.Optional<Scholarship> scholarshipOpt = scholarshipService.getScholarshipById(id);
            if (scholarshipOpt.isPresent()) {
                Scholarship scholarship = scholarshipOpt.get();
                model.addAttribute("scholarship", scholarship);
                // Institution is eagerly fetched in Scholarship entity, so it's available
                if (scholarship.getInstitution() != null) {
                    model.addAttribute("institution", scholarship.getInstitution());
                }
                return "scholarship-detail";
            } else {
                return "redirect:/scholarships";
            }
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ScholarshipController.class).error("Error loading scholarship detail: {}", e.getMessage(), e);
            return "redirect:/scholarships";
        }
    }
}
