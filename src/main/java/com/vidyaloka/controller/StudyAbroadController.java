package com.vidyaloka.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/study-abroad")
public class StudyAbroadController {

    @Autowired
    private com.vidyaloka.repository.InstitutionRepository institutionRepository;

    public static final List<String> COUNTRIES = Arrays.asList(
            "USA", "UK", "Canada", "Australia", "Germany", "France",
            "Singapore", "New Zealand", "Ireland", "Netherlands");

    @GetMapping
    public String studyAbroadHome(Model model) {
        model.addAttribute("countries", COUNTRIES);
        return "study-abroad/index";
    }

    @GetMapping("/{country}")
    public String countryDetail(@PathVariable String country, Model model) {
        try {
            List<com.vidyaloka.model.Institution> institutions;
            try {
                institutions = institutionRepository.findByCountry(country);
                if (institutions == null) {
                    institutions = new java.util.ArrayList<>();
                }
            } catch (Exception e) {
                institutions = new java.util.ArrayList<>();
            }
            model.addAttribute("country", country);
            model.addAttribute("institutions", institutions);
            return "study-abroad/country-detail";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudyAbroadController.class).error("Error loading country detail: {}", e.getMessage(), e);
            model.addAttribute("country", country);
            model.addAttribute("institutions", new java.util.ArrayList<>());
            return "study-abroad/country-detail";
        }
    }

    @GetMapping("/exams")
    public String exams(@RequestParam(required = false) String exam, Model model) {
        List<String> exams = Arrays.asList("GRE", "GMAT", "SAT", "IELTS", "TOEFL", "PTE");
        model.addAttribute("exams", exams);
        model.addAttribute("selectedExam", exam);
        return "study-abroad/exams";
    }

    @GetMapping("/exams/{examName}")
    public String examDetail(@PathVariable String examName, Model model) {
        ExamDetail exam = examDetails.get(examName.toUpperCase());
        if (exam == null) {
            return "redirect:/study-abroad/exams";
        }
        model.addAttribute("exam", exam);
        return "study-abroad/exam-detail";
    }

    @GetMapping("/universities")
    public String universities(@RequestParam(required = false) String country, Model model) {
        try {
            List<com.vidyaloka.model.Institution> institutions;
            if (country != null && !country.isEmpty()) {
                try {
                    institutions = institutionRepository.findByCountry(country);
                    if (institutions == null) {
                        institutions = new java.util.ArrayList<>();
                    }
                    model.addAttribute("selectedCountry", country);
                } catch (Exception e) {
                    institutions = new java.util.ArrayList<>();
                }
            } else {
                try {
                    institutions = institutionRepository.findByCountryIsNotNull();
                    if (institutions == null) {
                        institutions = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    institutions = new java.util.ArrayList<>();
                }
            }

            model.addAttribute("institutions", institutions);
            model.addAttribute("country", country); // For display logic
            model.addAttribute("countries", COUNTRIES);
            return "study-abroad/universities";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudyAbroadController.class).error("Error loading universities: {}", e.getMessage(), e);
            model.addAttribute("institutions", new java.util.ArrayList<>());
            model.addAttribute("country", country);
            model.addAttribute("countries", COUNTRIES);
            return "study-abroad/universities";
        }
    }

    private static final java.util.Map<String, ExamDetail> examDetails = new java.util.HashMap<>();

    static {
        examDetails.put("GRE", new ExamDetail("GRE", "Graduate Record Examination",
                "Verbal Reasoning, Quantitative Reasoning, Analytical Writing",
                "Year-round", "https://www.ets.org/gre",
                "The GRE General Test is a standardized test that is an admissions requirement for many graduate schools in the United States and Canada."));
        examDetails.put("GMAT", new ExamDetail("GMAT", "Graduate Management Admission Test",
                "Quantitative Reasoning, Verbal Reasoning, Data Insights",
                "Year-round", "https://www.mba.com/exams/gmat-exam",
                "The GMAT is a computer-adaptive test intended to assess certain analytical, writing, quantitative, verbal, and reading skills in written English for use in admission to a graduate management program, such as an MBA program."));
        examDetails.put("SAT", new ExamDetail("SAT", "Scholastic Assessment Test",
                "Reading, Writing and Language, Math",
                "August, October, November, December, March, May, June", "https://satsuite.collegeboard.org/sat",
                "The SAT is an entrance exam used by most colleges and universities to make admissions decisions."));
        examDetails.put("IELTS", new ExamDetail("IELTS", "International English Language Testing System",
                "Listening, Reading, Writing, Speaking",
                "up to 4 dates a month", "https://www.ielts.org/",
                "IELTS is an English language test for study, migration or work."));
        examDetails.put("TOEFL", new ExamDetail("TOEFL", "Test of English as a Foreign Language",
                "Reading, Listening, Speaking, Writing",
                "more than 60 times a year", "https://www.ets.org/toefl",
                "The TOEFL test is the premier test of academic English communication."));
        examDetails.put("PTE", new ExamDetail("PTE", "Pearson Test of English",
                "Speaking & Writing, Reading, Listening",
                "Year-round", "https://www.pearsonpte.com/",
                "PTE Academic is the first entirely computer-based English language test for international study and migration."));
    }

    public static class ExamDetail {
        private String name;
        private String fullName;
        private String syllabus;
        private String dates;
        private String officialUrl;
        private String guide;

        public ExamDetail(String name, String fullName, String syllabus, String dates, String officialUrl,
                String guide) {
            this.name = name;
            this.fullName = fullName;
            this.syllabus = syllabus;
            this.dates = dates;
            this.officialUrl = officialUrl;
            this.guide = guide;
        }

        public String getName() {
            return name;
        }

        public String getFullName() {
            return fullName;
        }

        public String getSyllabus() {
            return syllabus;
        }

        public String getDates() {
            return dates;
        }

        public String getOfficialUrl() {
            return officialUrl;
        }

        public String getGuide() {
            return guide;
        }
    }
}
