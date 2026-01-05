package com.vidyaloka.service;

import com.vidyaloka.model.*;
import com.vidyaloka.model.Course.DegreeLevel;
import com.vidyaloka.model.Exam.ExamCategory;
import com.vidyaloka.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * AI-Powered Future Planning Service
 * Provides comprehensive career guidance and next-step recommendations
 * based on student's interests, qualifications, and goals.
 */
@Service
public class AIFuturePlanningService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ExamRepository examRepository;

    /**
     * Get comprehensive AI-powered future planning for a student
     */
    public FuturePlan getFuturePlan(StudentProfile profile) {
        if (profile == null) {
            return createDefaultFuturePlan();
        }

        FuturePlan plan = new FuturePlan();
        plan.setStudentName(profile.getUser() != null ? profile.getUser().getUsername() : "Student");
        plan.setCurrentLevel(profile.getCurrentEducationLevel());
        plan.setInterests(profile.getInterests());
        plan.setCareerGoals(profile.getCareerGoals());

        // 1. Analyze current status
        plan.setCurrentStatus(analyzeCurrentStatus(profile));

        // 2. Recommended next courses/programs
        plan.setRecommendedCourses(getRecommendedCourses(profile));

        // 3. Recommended exams to take
        plan.setRecommendedExams(getRecommendedExams(profile));

        // 4. Career path suggestions
        plan.setCareerPaths(getCareerPathSuggestions(profile));

        // 5. Skill development recommendations
        plan.setSkillRecommendations(getSkillRecommendations(profile));

        // 6. Timeline and action plan
        plan.setActionPlan(getActionPlan(profile));

        // 7. Alternative pathways
        plan.setAlternativePathways(getAlternativePathways(profile));

        // 8. Industry insights and trends
        plan.setIndustryInsights(getIndustryInsights(profile));

        return plan;
    }

    /**
     * Analyze current status of the student
     */
    private String analyzeCurrentStatus(StudentProfile profile) {
        StringBuilder status = new StringBuilder();
        status.append("Based on your profile:\n\n");

        if (profile.getCurrentEducationLevel() != null) {
            status.append("• Current Education Level: ").append(profile.getCurrentEducationLevel()).append("\n");
        }
        if (profile.getQualificationPercentage() != null) {
            status.append("• Academic Performance: ").append(profile.getQualificationPercentage()).append("%\n");
            if (profile.getQualificationPercentage() >= 90) {
                status.append("  → Excellent performance! You're on track for top institutions.\n");
            } else if (profile.getQualificationPercentage() >= 75) {
                status.append("  → Good performance! Multiple options available.\n");
            } else if (profile.getQualificationPercentage() >= 60) {
                status.append("  → Satisfactory performance. Focus on skill development.\n");
            }
        }
        if (profile.getStreamOrField() != null) {
            status.append("• Stream/Field: ").append(profile.getStreamOrField()).append("\n");
        }
        if (profile.getInterestedField() != null) {
            status.append("• Interested Field: ").append(profile.getInterestedField()).append("\n");
        }

        return status.toString();
    }

    /**
     * Get recommended courses based on profile
     */
    private List<CourseRecommendation> getRecommendedCourses(StudentProfile profile) {
        List<CourseRecommendation> recommendations = new ArrayList<>();
        List<Course> allCourses = courseRepository.findAll();

        // Extract interests and goals
        Set<String> interests = extractInterests(profile);
        String careerGoals = profile.getCareerGoals() != null ? profile.getCareerGoals().toLowerCase() : "";
        String currentLevel = profile.getCurrentEducationLevel() != null
                ? profile.getCurrentEducationLevel().toLowerCase()
                : "";

        Map<Course, Double> courseScores = new HashMap<>();

        for (Course course : allCourses) {
            double score = 0.0;

            // Match interests
            if (matchesInterests(course, interests)) {
                score += 30.0;
            }

            // Match career goals
            if (matchesCareerGoals(course, careerGoals)) {
                score += 25.0;
            }

            // Match current education level
            if (matchesEducationLevel(course, currentLevel)) {
                score += 20.0;
            }

            // Match stream/field
            if (profile.getStreamOrField() != null && matchesStream(course, profile.getStreamOrField())) {
                score += 15.0;
            }

            // Match interested field
            if (profile.getInterestedField() != null && matchesInterestedField(course, profile.getInterestedField())) {
                score += 10.0;
            }

            if (score > 10.0) {
                courseScores.put(course, score);
            }
        }

        // Sort and get top recommendations
        List<Course> sortedCourses = courseScores.entrySet().stream()
                .sorted(Map.Entry.<Course, Double>comparingByValue().reversed())
                .limit(10)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        for (Course course : sortedCourses) {
            CourseRecommendation rec = new CourseRecommendation();
            rec.setCourse(course);
            rec.setMatchScore(courseScores.get(course));
            rec.setReasoning(generateCourseReasoning(profile, course));
            rec.setPriority(calculatePriority(courseScores.get(course)));
            recommendations.add(rec);
        }

        return recommendations;
    }

    /**
     * Get recommended exams to take
     */
    private List<ExamRecommendation> getRecommendedExams(StudentProfile profile) {
        List<ExamRecommendation> recommendations = new ArrayList<>();
        List<Exam> allExams = examRepository.findAll();

        Set<String> interests = extractInterests(profile);
        String currentLevel = profile.getCurrentEducationLevel() != null
                ? profile.getCurrentEducationLevel().toLowerCase()
                : "";
        String careerGoals = profile.getCareerGoals() != null ? profile.getCareerGoals().toLowerCase() : "";

        Map<Exam, Double> examScores = new HashMap<>();

        for (Exam exam : allExams) {
            double score = 0.0;

            // Match exam category with interests
            if (matchesExamInterests(exam, interests)) {
                score += 35.0;
            }

            // Match exam level with current education
            if (matchesExamLevel(exam, currentLevel)) {
                score += 30.0;
            }

            // Match exam with career goals
            if (matchesExamCareerGoals(exam, careerGoals)) {
                score += 25.0;
            }

            // Match stream
            if (profile.getStreamOrField() != null && matchesExamStream(exam, profile.getStreamOrField())) {
                score += 10.0;
            }

            if (score > 15.0) {
                examScores.put(exam, score);
            }
        }

        // Sort and get top recommendations
        List<Exam> sortedExams = examScores.entrySet().stream()
                .sorted(Map.Entry.<Exam, Double>comparingByValue().reversed())
                .limit(8)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        for (Exam exam : sortedExams) {
            ExamRecommendation rec = new ExamRecommendation();
            rec.setExam(exam);
            rec.setMatchScore(examScores.get(exam));
            rec.setReasoning(generateExamReasoning(profile, exam));
            rec.setTimeline(getExamTimeline(exam));
            recommendations.add(rec);
        }

        return recommendations;
    }

    /**
     * Get career path suggestions
     */
    private List<CareerPath> getCareerPathSuggestions(StudentProfile profile) {
        List<CareerPath> paths = new ArrayList<>();
        Set<String> interests = extractInterests(profile);
        String careerGoals = profile.getCareerGoals() != null ? profile.getCareerGoals() : "";
        String currentLevel = profile.getCurrentEducationLevel() != null ? profile.getCurrentEducationLevel() : "";

        // Engineering Career Path
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(engineering|technology|computer|software|ai|data).*")) ||
                careerGoals.matches("(?i).*(engineer|developer|programmer|tech).*")) {
            CareerPath engPath = new CareerPath();
            engPath.setPathName("Engineering & Technology");
            engPath.setDescription("Build a career in engineering and technology fields");
            engPath.setSteps(generateDynamicSteps(currentLevel, "ENGINEERING"));
            engPath.setDuration("4-6 years");
            engPath.setSalaryRange("₹5-25 LPA (Fresher)");
            engPath.setJobTitles(
                    Arrays.asList("Software Engineer", "Data Scientist", "AI Engineer", "DevOps Engineer"));
            paths.add(engPath);
        }

        // Medical Career Path
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(medical|doctor|healthcare|biology).*")) ||
                careerGoals.matches("(?i).*(doctor|medical|surgeon).*")) {
            CareerPath medPath = new CareerPath();
            medPath.setPathName("Medical & Healthcare");
            medPath.setDescription("Pursue a career in medical sciences and healthcare");
            medPath.setSteps(generateDynamicSteps(currentLevel, "MEDICAL"));
            medPath.setDuration("8-10 years");
            medPath.setSalaryRange("₹10-50 LPA+ (After specialization)");
            medPath.setJobTitles(
                    Arrays.asList("General Physician", "Surgeon", "Specialist Doctor", "Medical Researcher"));
            paths.add(medPath);
        }

        // Business & Management Career Path
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(business|management|mba|finance|marketing).*")) ||
                careerGoals.matches("(?i).*(manager|business|entrepreneur|executive).*")) {
            CareerPath businessPath = new CareerPath();
            businessPath.setPathName("Business & Management");
            businessPath.setDescription("Build leadership and management career");
            businessPath.setSteps(generateDynamicSteps(currentLevel, "MANAGEMENT"));
            businessPath.setDuration("5-7 years");
            businessPath.setSalaryRange("₹8-30 LPA (Post-MBA)");
            businessPath.setJobTitles(
                    Arrays.asList("Business Analyst", "Product Manager", "Marketing Manager", "CEO/Founder"));
            paths.add(businessPath);
        }

        // Research & Academics Path
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(research|academic|scientist|professor).*")) ||
                careerGoals.matches("(?i).*(research|scientist|professor|phd).*")) {
            CareerPath researchPath = new CareerPath();
            researchPath.setPathName("Research & Academia");
            researchPath.setDescription("Pursue research and academic career");
            researchPath.setSteps(generateDynamicSteps(currentLevel, "RESEARCH"));
            researchPath.setDuration("7-10 years");
            researchPath.setSalaryRange("₹6-15 LPA (Starting)");
            researchPath.setJobTitles(Arrays.asList("Research Scientist", "Assistant Professor", "Research Associate",
                    "Post-Doctoral Fellow"));
            paths.add(researchPath);
        }

        // Designing & Creative Arts Path
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(design|art|creative|fashion|animation).*")) ||
                careerGoals.matches("(?i).*(designer|artist|animator).*")) {
            CareerPath designPath = new CareerPath();
            designPath.setPathName("Design & Creative Arts");
            designPath.setDescription("Pursue a career in design, fashion, or creative arts");
            designPath.setSteps(generateDynamicSteps(currentLevel, "DESIGN"));
            designPath.setDuration("4-5 years");
            designPath.setSalaryRange("₹4-12 LPA (Fresher)");
            designPath
                    .setJobTitles(Arrays.asList("Graphic Designer", "UX/UI Designer", "Fashion Designer", "Animator"));
            paths.add(designPath);
        }

        return paths.isEmpty() ? getDefaultCareerPaths() : paths;
    }

    /**
     * Generate dynamic steps based on current education level
     */
    private List<String> generateDynamicSteps(String currentLevel, String type) {
        List<String> steps = new ArrayList<>();
        String levelLower = currentLevel.toLowerCase();

        // Determine starting point
        boolean isSchool = levelLower.contains("10") || levelLower.contains("school") || levelLower.contains("ssc");
        boolean isHighSchool = levelLower.contains("12") || levelLower.contains("hsc") || levelLower.contains("inter");
        boolean isGrad = levelLower.contains("bachelor") || levelLower.contains("undergrad")
                || levelLower.contains("degree");

        // Step 1: Foundation (if school student)
        if (isSchool) {
            if (type.equals("ENGINEERING") || type.equals("RESEARCH")) {
                steps.add("Complete 11th & 12th (Science Stream with Maths)");
            } else if (type.equals("MEDICAL")) {
                steps.add("Complete 11th & 12th (Science Stream with Biology)");
            } else if (type.equals("MANAGEMENT")) {
                steps.add("Complete 11th & 12th (Commerce, Arts or Science)");
            } else if (type.equals("DESIGN")) {
                steps.add("Complete 11th & 12th (Any Stream)");
            }
        }

        // Step 2: Entrance Exams
        if (isSchool || isHighSchool) {
            if (type.equals("ENGINEERING")) {
                steps.add("Prepare for and clear JEE Main/Advanced or State CETs");
            } else if (type.equals("MEDICAL")) {
                steps.add("Prepare for and clear NEET UG");
            } else if (type.equals("MANAGEMENT")) {
                if (isHighSchool)
                    steps.add("Consider BBA/IPM entrance exams (IPMAT, NPAT)");
            } else if (type.equals("DESIGN")) {
                steps.add("Prepare for Design Entrances (NID DAT, NIFT, UCEED)");
            } else if (type.equals("RESEARCH")) {
                steps.add("Clear relevant entrance exams for B.Sc/BS");
            }
        }

        // Step 3: Undergraduate Degree
        if (isSchool || isHighSchool) {
            if (type.equals("ENGINEERING")) {
                steps.add("Pursue B.Tech/B.E. in your chosen specialization");
            } else if (type.equals("MEDICAL")) {
                steps.add("Complete MBBS (5.5 years including internship)");
            } else if (type.equals("MANAGEMENT")) {
                steps.add("Pursue BBA, B.Com, or distinct Bachelor's degree");
            } else if (type.equals("DESIGN")) {
                steps.add("Pursue B.Des / B.F.Tech");
            } else if (type.equals("RESEARCH")) {
                steps.add("Complete Bachelor's (B.Sc) in chosen field");
            }
        }

        // Step 4: Advanced/Specialization (For all levels)
        if (type.equals("ENGINEERING")) {
            steps.add("Build portfolio: Internships, Projects, and Certifications");
            if (isGrad)
                steps.add("Consider M.Tech (GATE) or Master's abroad");
        } else if (type.equals("MEDICAL")) {
            if (!isGrad)
                steps.add("Clear NEET PG for specialization");
            steps.add("Pursue MD/MS (3 years specialization)");
        } else if (type.equals("MANAGEMENT")) {
            steps.add("Prepare for CAT/GMAT/XAT");
            steps.add("Pursue MBA/PGDM from top B-School");
        } else if (type.equals("DESIGN")) {
            steps.add("Build Design Portfolio & Internships");
            if (isGrad)
                steps.add("Consider M.Des for specialization");
        } else if (type.equals("RESEARCH")) {
            if (isGrad)
                steps.add("Clear CSIR-NET/JRF or GATE");
            steps.add("Pursue Master's (M.Sc) and then Ph.D.");
        }

        // Step 5: Career Entry
        steps.add("Enter Industry / Start Practice / Begin Research Career");

        return steps;
    }

    /**
     * Get skill development recommendations
     */
    private List<SkillRecommendation> getSkillRecommendations(StudentProfile profile) {
        List<SkillRecommendation> recommendations = new ArrayList<>();
        Set<String> currentSkills = extractSkills(profile);
        Set<String> interests = extractInterests(profile);

        // Technical Skills
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(programming|software|technology|computer).*"))) {
            if (!currentSkills.contains("python")) {
                recommendations.add(
                        new SkillRecommendation("Python Programming", "Essential for data science and AI", "HIGH"));
            }
            if (!currentSkills.contains("java")) {
                recommendations.add(new SkillRecommendation("Java/Full Stack Development",
                        "Core for software development", "HIGH"));
            }
            recommendations
                    .add(new SkillRecommendation("Cloud Computing (AWS/Azure)", "Industry-standard skill", "MEDIUM"));
        }

        // Business Skills
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(business|management|marketing).*"))) {
            recommendations.add(new SkillRecommendation("Digital Marketing", "Essential for modern business", "HIGH"));
            recommendations.add(new SkillRecommendation("Data Analytics", "Business intelligence skill", "HIGH"));
            recommendations
                    .add(new SkillRecommendation("Leadership & Communication", "Soft skills for management", "MEDIUM"));
        }

        // Always recommend these
        if (!currentSkills.contains("communication")) {
            recommendations.add(new SkillRecommendation("Business Communication", "Critical for all careers", "HIGH"));
        }
        if (!currentSkills.contains("english")) {
            recommendations.add(
                    new SkillRecommendation("English Proficiency", "Important for global opportunities", "MEDIUM"));
        }

        return recommendations;
    }

    /**
     * Get action plan with timeline
     */
    private ActionPlan getActionPlan(StudentProfile profile) {
        ActionPlan plan = new ActionPlan();
        String currentLevel = profile.getCurrentEducationLevel() != null
                ? profile.getCurrentEducationLevel().toLowerCase()
                : "";

        List<ActionItem> items = new ArrayList<>();

        // Immediate actions (0-3 months)
        ActionItem immediate = new ActionItem();
        immediate.setTimeline("Immediate (0-3 months)");
        immediate.setActions(new ArrayList<>());

        if (currentLevel.contains("12") || currentLevel.contains("higher secondary")) {
            immediate.getActions().add("Research and shortlist colleges/universities");
            immediate.getActions().add("Register for relevant entrance exams");
            immediate.getActions().add("Start exam preparation");
            immediate.getActions().add("Build a strong profile with extracurriculars");
        } else if (currentLevel.contains("graduate") || currentLevel.contains("bachelor")) {
            immediate.getActions().add("Decide on higher studies vs job");
            immediate.getActions().add("Prepare for CAT/GATE/other entrance exams if pursuing PG");
            immediate.getActions().add("Build portfolio and resume");
            immediate.getActions().add("Apply for internships");
        } else {
            immediate.getActions().add("Focus on current academics");
            immediate.getActions().add("Explore career interests");
            immediate.getActions().add("Develop foundational skills");
        }
        items.add(immediate);

        // Short-term (3-12 months)
        ActionItem shortTerm = new ActionItem();
        shortTerm.setTimeline("Short-term (3-12 months)");
        shortTerm.setActions(new ArrayList<>());
        shortTerm.getActions().add("Complete entrance exam registrations");
        shortTerm.getActions().add("Intensive exam preparation");
        shortTerm.getActions().add("Attend career counseling sessions");
        shortTerm.getActions().add("Build relevant skills through online courses");
        items.add(shortTerm);

        // Medium-term (1-2 years)
        ActionItem mediumTerm = new ActionItem();
        mediumTerm.setTimeline("Medium-term (1-2 years)");
        mediumTerm.setActions(new ArrayList<>());
        mediumTerm.getActions().add("Secure admission in chosen program");
        mediumTerm.getActions().add("Excel in academics");
        mediumTerm.getActions().add("Participate in internships/projects");
        mediumTerm.getActions().add("Network with industry professionals");
        items.add(mediumTerm);

        // Long-term (2-5 years)
        ActionItem longTerm = new ActionItem();
        longTerm.setTimeline("Long-term (2-5 years)");
        longTerm.setActions(new ArrayList<>());
        longTerm.getActions().add("Complete degree program");
        longTerm.getActions().add("Build strong professional network");
        longTerm.getActions().add("Gain work experience or pursue higher studies");
        longTerm.getActions().add("Achieve career goals");
        items.add(longTerm);

        plan.setActionItems(items);
        return plan;
    }

    /**
     * Get alternative pathways
     */
    private List<AlternativePathway> getAlternativePathways(StudentProfile profile) {
        List<AlternativePathway> pathways = new ArrayList<>();

        // Online/Distance Learning Pathway
        AlternativePathway onlinePath = new AlternativePathway();
        onlinePath.setPathwayName("Online & Distance Learning");
        onlinePath.setDescription("Flexible learning option while working or other commitments");
        onlinePath.setAdvantages(
                Arrays.asList("Flexible schedule", "Cost-effective", "Work while studying", "Self-paced learning"));
        onlinePath.setBestFor("Working professionals or those with time constraints");
        pathways.add(onlinePath);

        // Skill-based Pathway
        AlternativePathway skillPath = new AlternativePathway();
        skillPath.setPathwayName("Skill-Based & Certification Route");
        skillPath.setDescription("Focus on practical skills and industry certifications");
        skillPath.setAdvantages(
                Arrays.asList("Faster entry to job market", "Industry-focused", "Practical skills", "Lower cost"));
        skillPath.setBestFor("Career changers or those seeking quick skill upgrade");
        pathways.add(skillPath);

        // Entrepreneurship Pathway
        if (profile.getCareerGoals() != null
                && profile.getCareerGoals().matches("(?i).*(entrepreneur|startup|business).*")) {
            AlternativePathway entrePath = new AlternativePathway();
            entrePath.setPathwayName("Entrepreneurship Route");
            entrePath.setDescription("Start your own business or join startups");
            entrePath.setAdvantages(Arrays.asList("Independence", "High growth potential", "Innovation", "Ownership"));
            entrePath.setBestFor("Self-motivated individuals with business ideas");
            pathways.add(entrePath);
        }

        return pathways;
    }

    /**
     * Get industry insights and trends
     */
    private IndustryInsights getIndustryInsights(StudentProfile profile) {
        IndustryInsights insights = new IndustryInsights();
        Set<String> interests = extractInterests(profile);

        insights.setTrendingFields(new ArrayList<>());
        insights.setGrowthSectors(new ArrayList<>());
        insights.setFutureSkills(new ArrayList<>());

        // Tech insights
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(technology|computer|ai|software).*"))) {
            insights.getTrendingFields().add("Artificial Intelligence & Machine Learning - Massive growth expected");
            insights.getTrendingFields().add("Data Science - High demand in all sectors");
            insights.getTrendingFields().add("Cybersecurity - Critical need in digital world");
            insights.getGrowthSectors().add("EdTech - Growing at 20%+ annually");
            insights.getGrowthSectors().add("FinTech - Rapid digital transformation");
            insights.getFutureSkills().add("AI/ML Engineering");
            insights.getFutureSkills().add("Cloud Architecture");
            insights.getFutureSkills().add("Blockchain Development");
        }

        // Business insights
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(business|management|marketing).*"))) {
            insights.getTrendingFields().add("Digital Marketing - Essential for all businesses");
            insights.getTrendingFields().add("Business Analytics - Data-driven decision making");
            insights.getTrendingFields().add("Sustainable Business - ESG focus");
            insights.getGrowthSectors().add("E-commerce - Continuous expansion");
            insights.getGrowthSectors().add("Healthcare Management - Growing industry");
            insights.getFutureSkills().add("Digital Transformation");
            insights.getFutureSkills().add("Sustainability Consulting");
        }

        // Medical insights
        if (interests.stream().anyMatch(i -> i.matches("(?i).*(medical|healthcare|doctor).*"))) {
            insights.getTrendingFields().add("Telemedicine - Post-pandemic growth");
            insights.getTrendingFields().add("Medical Research - New discoveries");
            insights.getTrendingFields().add("Healthcare Technology - AI in medicine");
            insights.getGrowthSectors().add("Private Healthcare - Expanding rapidly");
            insights.getGrowthSectors().add("Medical Tourism - Global opportunity");
        }

        return insights;
    }

    // Helper methods
    private Set<String> extractInterests(StudentProfile profile) {
        Set<String> interests = new HashSet<>();
        if (profile.getInterests() != null) {
            Stream.of(profile.getInterests().split(","))
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .forEach(interests::add);
        }
        if (profile.getInterestedField() != null) {
            interests.add(profile.getInterestedField().toLowerCase());
        }
        return interests;
    }

    private Set<String> extractSkills(StudentProfile profile) {
        Set<String> skills = new HashSet<>();
        if (profile.getSkills() != null) {
            Stream.of(profile.getSkills().split(","))
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .forEach(skills::add);
        }
        return skills;
    }

    private boolean matchesInterests(Course course, Set<String> interests) {
        String courseName = course.getName().toLowerCase();
        String category = course.getCategory() != null ? course.getCategory().name().toLowerCase() : "";
        return interests.stream().anyMatch(i -> courseName.contains(i) || category.contains(i));
    }

    private boolean matchesCareerGoals(Course course, String careerGoals) {
        if (careerGoals.isEmpty())
            return false;
        String courseName = course.getName().toLowerCase();
        String category = course.getCategory() != null ? course.getCategory().name().toLowerCase() : "";
        String lowerCareerGoals = careerGoals.toLowerCase();
        return courseName.contains(lowerCareerGoals) ||
                category.contains(lowerCareerGoals) ||
                lowerCareerGoals.contains(category);
    }

    private boolean matchesEducationLevel(Course course, String currentLevel) {
        if (currentLevel.isEmpty())
            return false;
        DegreeLevel degree = course.getDegree();
        if (degree == null)
            return false;

        if (currentLevel.contains("12") || currentLevel.contains("higher secondary")) {
            return degree == DegreeLevel.UG || degree == DegreeLevel.DIPLOMA;
        } else if (currentLevel.contains("graduate") || currentLevel.contains("bachelor")) {
            return degree == DegreeLevel.PG || degree == DegreeLevel.PG_DIPLOMA;
        }
        return true;
    }

    private boolean matchesStream(Course course, String stream) {
        String category = course.getCategory() != null ? course.getCategory().name() : "";
        return category.toLowerCase().contains(stream.toLowerCase()) ||
                stream.toLowerCase().contains(category.toLowerCase());
    }

    private boolean matchesInterestedField(Course course, String interestedField) {
        String category = course.getCategory() != null ? course.getCategory().name() : "";
        String courseName = course.getName().toLowerCase();
        return category.toLowerCase().contains(interestedField.toLowerCase()) ||
                courseName.contains(interestedField.toLowerCase());
    }

    private boolean matchesExamInterests(Exam exam, Set<String> interests) {
        String examName = exam.getName().toLowerCase();
        String category = exam.getCategory() != null ? exam.getCategory().name().toLowerCase() : "";
        return interests.stream().anyMatch(i -> examName.contains(i) || category.contains(i));
    }

    private boolean matchesExamLevel(Exam exam, String currentLevel) {
        if (currentLevel.isEmpty())
            return false;
        Exam.ExamLevel level = exam.getExamLevel();
        if (level == null)
            return false;

        if (currentLevel.contains("12") || currentLevel.contains("higher secondary")) {
            return level == Exam.ExamLevel.NATIONAL || level == Exam.ExamLevel.BOARD;
        }
        return true;
    }

    private boolean matchesExamCareerGoals(Exam exam, String careerGoals) {
        if (careerGoals.isEmpty())
            return false;
        String examName = exam.getName().toLowerCase();
        return careerGoals.toLowerCase().contains(examName) || examName.contains(careerGoals.toLowerCase());
    }

    private boolean matchesExamStream(Exam exam, String stream) {
        ExamCategory category = exam.getCategory();
        if (category == null)
            return false;
        return category.name().toLowerCase().contains(stream.toLowerCase());
    }

    private String generateCourseReasoning(StudentProfile profile, Course course) {
        StringBuilder reasoning = new StringBuilder();
        reasoning.append("This course aligns with your ");

        if (profile.getInterestedField() != null) {
            reasoning.append("interest in ").append(profile.getInterestedField());
        }
        if (profile.getCareerGoals() != null) {
            reasoning.append(" and career goals in ").append(profile.getCareerGoals());
        }
        reasoning.append(". ");
        reasoning.append("It will help you build the necessary skills and qualifications.");

        return reasoning.toString();
    }

    private String generateExamReasoning(StudentProfile profile, Exam exam) {
        return "This exam is essential for admission to programs matching your interests and career goals. " +
                "Prepare well to secure admission in top institutions.";
    }

    private String getExamTimeline(Exam exam) {
        if (exam.getExamDate() != null) {
            return "Exam Date: " + exam.getExamDate().toString();
        }
        if (exam.getRegistrationEndDate() != null) {
            return "Registration closes: " + exam.getRegistrationEndDate().toString();
        }
        return "Check official website for dates";
    }

    private String calculatePriority(double score) {
        if (score >= 60)
            return "HIGH";
        if (score >= 40)
            return "MEDIUM";
        return "LOW";
    }

    private FuturePlan createDefaultFuturePlan() {
        FuturePlan plan = new FuturePlan();
        plan.setCurrentStatus("Please create your student profile to get personalized future planning.");
        return plan;
    }

    private List<CareerPath> getDefaultCareerPaths() {
        List<CareerPath> paths = new ArrayList<>();

        CareerPath generalPath = new CareerPath();
        generalPath.setPathName("General Career Development");
        generalPath.setDescription("Build a successful career through continuous learning");
        generalPath.setSteps(Arrays.asList(
                "1. Identify your interests and strengths",
                "2. Choose appropriate education path",
                "3. Develop relevant skills",
                "4. Gain practical experience",
                "5. Network and grow professionally"));
        generalPath.setDuration("Ongoing");
        generalPath.setSalaryRange("Varies by field");
        paths.add(generalPath);

        return paths;
    }

    // Inner classes for response structure
    public static class FuturePlan {
        private String studentName;
        private String currentLevel;
        private String interests;
        private String careerGoals;
        private String currentStatus;
        private List<CourseRecommendation> recommendedCourses;
        private List<ExamRecommendation> recommendedExams;
        private List<CareerPath> careerPaths;
        private List<SkillRecommendation> skillRecommendations;
        private ActionPlan actionPlan;
        private List<AlternativePathway> alternativePathways;
        private IndustryInsights industryInsights;

        // Getters and setters
        public String getStudentName() {
            return studentName;
        }

        public void setStudentName(String studentName) {
            this.studentName = studentName;
        }

        public String getCurrentLevel() {
            return currentLevel;
        }

        public void setCurrentLevel(String currentLevel) {
            this.currentLevel = currentLevel;
        }

        public String getInterests() {
            return interests;
        }

        public void setInterests(String interests) {
            this.interests = interests;
        }

        public String getCareerGoals() {
            return careerGoals;
        }

        public void setCareerGoals(String careerGoals) {
            this.careerGoals = careerGoals;
        }

        public String getCurrentStatus() {
            return currentStatus;
        }

        public void setCurrentStatus(String currentStatus) {
            this.currentStatus = currentStatus;
        }

        public List<CourseRecommendation> getRecommendedCourses() {
            return recommendedCourses;
        }

        public void setRecommendedCourses(List<CourseRecommendation> recommendedCourses) {
            this.recommendedCourses = recommendedCourses;
        }

        public List<ExamRecommendation> getRecommendedExams() {
            return recommendedExams;
        }

        public void setRecommendedExams(List<ExamRecommendation> recommendedExams) {
            this.recommendedExams = recommendedExams;
        }

        public List<CareerPath> getCareerPaths() {
            return careerPaths;
        }

        public void setCareerPaths(List<CareerPath> careerPaths) {
            this.careerPaths = careerPaths;
        }

        public List<SkillRecommendation> getSkillRecommendations() {
            return skillRecommendations;
        }

        public void setSkillRecommendations(List<SkillRecommendation> skillRecommendations) {
            this.skillRecommendations = skillRecommendations;
        }

        public ActionPlan getActionPlan() {
            return actionPlan;
        }

        public void setActionPlan(ActionPlan actionPlan) {
            this.actionPlan = actionPlan;
        }

        public List<AlternativePathway> getAlternativePathways() {
            return alternativePathways;
        }

        public void setAlternativePathways(List<AlternativePathway> alternativePathways) {
            this.alternativePathways = alternativePathways;
        }

        public IndustryInsights getIndustryInsights() {
            return industryInsights;
        }

        public void setIndustryInsights(IndustryInsights industryInsights) {
            this.industryInsights = industryInsights;
        }
    }

    public static class CourseRecommendation {
        private Course course;
        private Double matchScore;
        private String reasoning;
        private String priority;

        // Getters and setters
        public Course getCourse() {
            return course;
        }

        public void setCourse(Course course) {
            this.course = course;
        }

        public Double getMatchScore() {
            return matchScore;
        }

        public void setMatchScore(Double matchScore) {
            this.matchScore = matchScore;
        }

        public String getReasoning() {
            return reasoning;
        }

        public void setReasoning(String reasoning) {
            this.reasoning = reasoning;
        }

        public String getPriority() {
            return priority;
        }

        public void setPriority(String priority) {
            this.priority = priority;
        }
    }

    public static class ExamRecommendation {
        private Exam exam;
        private Double matchScore;
        private String reasoning;
        private String timeline;

        // Getters and setters
        public Exam getExam() {
            return exam;
        }

        public void setExam(Exam exam) {
            this.exam = exam;
        }

        public Double getMatchScore() {
            return matchScore;
        }

        public void setMatchScore(Double matchScore) {
            this.matchScore = matchScore;
        }

        public String getReasoning() {
            return reasoning;
        }

        public void setReasoning(String reasoning) {
            this.reasoning = reasoning;
        }

        public String getTimeline() {
            return timeline;
        }

        public void setTimeline(String timeline) {
            this.timeline = timeline;
        }
    }

    public static class CareerPath {
        private String pathName;
        private String description;
        private List<String> steps;
        private String duration;
        private String salaryRange;
        private List<String> jobTitles;

        // Getters and setters
        public String getPathName() {
            return pathName;
        }

        public void setPathName(String pathName) {
            this.pathName = pathName;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public List<String> getSteps() {
            return steps;
        }

        public void setSteps(List<String> steps) {
            this.steps = steps;
        }

        public String getDuration() {
            return duration;
        }

        public void setDuration(String duration) {
            this.duration = duration;
        }

        public String getSalaryRange() {
            return salaryRange;
        }

        public void setSalaryRange(String salaryRange) {
            this.salaryRange = salaryRange;
        }

        public List<String> getJobTitles() {
            return jobTitles;
        }

        public void setJobTitles(List<String> jobTitles) {
            this.jobTitles = jobTitles;
        }
    }

    public static class SkillRecommendation {
        private String skillName;
        private String description;
        private String priority;

        public SkillRecommendation() {
        }

        public SkillRecommendation(String skillName, String description, String priority) {
            this.skillName = skillName;
            this.description = description;
            this.priority = priority;
        }

        // Getters and setters
        public String getSkillName() {
            return skillName;
        }

        public void setSkillName(String skillName) {
            this.skillName = skillName;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getPriority() {
            return priority;
        }

        public void setPriority(String priority) {
            this.priority = priority;
        }
    }

    public static class ActionPlan {
        private List<ActionItem> actionItems;

        // Getters and setters
        public List<ActionItem> getActionItems() {
            return actionItems;
        }

        public void setActionItems(List<ActionItem> actionItems) {
            this.actionItems = actionItems;
        }
    }

    public static class ActionItem {
        private String timeline;
        private List<String> actions;

        // Getters and setters
        public String getTimeline() {
            return timeline;
        }

        public void setTimeline(String timeline) {
            this.timeline = timeline;
        }

        public List<String> getActions() {
            return actions;
        }

        public void setActions(List<String> actions) {
            this.actions = actions;
        }
    }

    public static class AlternativePathway {
        private String pathwayName;
        private String description;
        private List<String> advantages;
        private String bestFor;

        // Getters and setters
        public String getPathwayName() {
            return pathwayName;
        }

        public void setPathwayName(String pathwayName) {
            this.pathwayName = pathwayName;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public List<String> getAdvantages() {
            return advantages;
        }

        public void setAdvantages(List<String> advantages) {
            this.advantages = advantages;
        }

        public String getBestFor() {
            return bestFor;
        }

        public void setBestFor(String bestFor) {
            this.bestFor = bestFor;
        }
    }

    public static class IndustryInsights {
        private List<String> trendingFields;
        private List<String> growthSectors;
        private List<String> futureSkills;

        // Getters and setters
        public List<String> getTrendingFields() {
            return trendingFields;
        }

        public void setTrendingFields(List<String> trendingFields) {
            this.trendingFields = trendingFields;
        }

        public List<String> getGrowthSectors() {
            return growthSectors;
        }

        public void setGrowthSectors(List<String> growthSectors) {
            this.growthSectors = growthSectors;
        }

        public List<String> getFutureSkills() {
            return futureSkills;
        }

        public void setFutureSkills(List<String> futureSkills) {
            this.futureSkills = futureSkills;
        }
    }
}
