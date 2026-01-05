package com.vidyaloka.controller;

import com.vidyaloka.service.AlumniSalaryService;
import com.vidyaloka.service.InstitutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/alumni-salary")
public class AlumniSalaryController {

    @Autowired
    private AlumniSalaryService alumniSalaryService;

    @Autowired
    private InstitutionService institutionService;

    @GetMapping("/institution/{institutionId}")
    public String institutionSalaries(@PathVariable Long institutionId, Model model) {
        var institution = institutionService.getInstitutionById(institutionId);
        if (institution.isPresent()) {
            var salaries = alumniSalaryService.getSalariesByInstitution(institutionId);
            var avgSalary = alumniSalaryService.getAverageSalaryByInstitution(institutionId);
            
            model.addAttribute("institution", institution.get());
            model.addAttribute("salaries", salaries);
            model.addAttribute("averageSalary", avgSalary);
        }
        return "alumni-salary/institution";
    }

    @GetMapping("/company")
    public String companySalaries(@RequestParam String company, Model model) {
        var salaries = alumniSalaryService.getSalariesByCompany(company);
        model.addAttribute("company", company);
        model.addAttribute("salaries", salaries);
        return "alumni-salary/company";
    }

    @GetMapping("/role")
    public String roleSalaries(@RequestParam String role, Model model) {
        var salaries = alumniSalaryService.getSalariesByRole(role);
        model.addAttribute("role", role);
        model.addAttribute("salaries", salaries);
        return "alumni-salary/role";
    }
}

