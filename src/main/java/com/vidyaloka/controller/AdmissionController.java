package com.vidyaloka.controller;

import com.vidyaloka.service.InstitutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AdmissionController {

    @Autowired
    private InstitutionService institutionService;

    @GetMapping("/apply/{institutionId}")
    public String showApplyForm(@PathVariable Long institutionId, Model model) {
        var institutionOpt = institutionService.getInstitutionById(institutionId);
        if (institutionOpt.isEmpty()) {
            return "redirect:/institutions";
        }

        var institution = institutionOpt.get();
        String name = institution.getName().toLowerCase();

        // Smart Redirect Logic
        if (name.contains("iit") || name.contains("nit") || name.contains("indian institute of technology")
                || name.contains("national institute of technology")) {
            return "redirect:https://jeemain.nta.nic.in/";
        }

        if (institution.getWebsite() != null && !institution.getWebsite().isEmpty()) {
            return "redirect:" + institution.getWebsite();
        }

        // Fallback if website is missing (maybe show internal form or stay on page)
        // For now, let's fall back to the internal form as a safe default if no website
        // is found,
        // OR just redirect back to detail page. Let's redirect to detail page with
        // error/info?
        // Or actually, keeping the internal form as fallback is a good UX if we don't
        // have a URL.
        model.addAttribute("institution", institution);
        return "apply-form";
    }

    @PostMapping("/apply/{institutionId}")
    public String submitApplication(@PathVariable Long institutionId, Model model) {
        var institutionOpt = institutionService.getInstitutionById(institutionId);
        if (institutionOpt.isEmpty()) {
            return "redirect:/institutions";
        }
        model.addAttribute("institution", institutionOpt.get());
        model.addAttribute("success",
                "Your application to " + institutionOpt.get().getName() + " has been submitted successfully!");
        return "apply-success";
    }
}
