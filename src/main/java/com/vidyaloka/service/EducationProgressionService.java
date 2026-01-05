package com.vidyaloka.service;

import com.vidyaloka.dto.EducationPath;
import com.vidyaloka.model.StudentProfile;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Service to generate education progression paths based on student's current qualification
 */
@Service
public class EducationProgressionService {

    /**
     * Generate education progression path based on student profile
     */
    public EducationPath generateEducationPath(StudentProfile profile) {
        EducationPath path = new EducationPath();
        
        if (profile == null) {
            return path;
        }
        
        String currentLevel = profile.getCurrentEducationLevel();
        String qualification = profile.getQualificationName();
        String stream = profile.getStreamOrField();
        String interestedField = profile.getInterestedField();
        
        path.setCurrentLevel(currentLevel);
        path.setCurrentQualification(qualification);
        
        // Generate preceding education steps
        path.setPrecedingSteps(generatePrecedingSteps(currentLevel, stream));
        
        // Generate next education steps
        path.setNextSteps(generateNextSteps(currentLevel, stream, interestedField, profile));
        
        // Generate recommended path
        path.setRecommendedPath(generateRecommendedPath(profile));
        
        return path;
    }
    
    /**
     * Generate preceding education steps (what student has already completed)
     */
    private List<EducationPath.EducationStep> generatePrecedingSteps(String currentLevel, String stream) {
        List<EducationPath.EducationStep> steps = new ArrayList<>();
        
        if (currentLevel == null) {
            return steps;
        }
        
        String levelLower = currentLevel.toLowerCase();
        
        // If student is at 12th level, show 10th as preceding
        if (levelLower.contains("12th") || levelLower.contains("12") || levelLower.contains("higher secondary")) {
            EducationPath.EducationStep step10 = new EducationPath.EducationStep();
            step10.setLevel("10th Standard");
            step10.setQualification("Secondary School Certificate (SSC)");
            step10.setDescription("Completed 10th standard education");
            step10.setDuration("2 years (Class 9-10)");
            step10.setEligibility("Completed Class 8");
            step10.setExams("Board Exams (CBSE/ICSE/State Board)");
            step10.setCompleted(true);
            steps.add(step10);
        }
        
        // If student is at Graduate level, show 12th as preceding
        if (levelLower.contains("graduate") || levelLower.contains("degree") || levelLower.contains("bachelor") || 
            levelLower.contains("b.tech") || levelLower.contains("btech") || levelLower.contains("b.e")) {
            
            EducationPath.EducationStep step12 = new EducationPath.EducationStep();
            step12.setLevel("12th Standard");
            step12.setQualification("Higher Secondary Certificate (HSC)");
            step12.setDescription("Completed 12th standard education");
            step12.setDuration("2 years (Class 11-12)");
            step12.setEligibility("Completed Class 10");
            step12.setExams("Board Exams (CBSE/ICSE/State Board)");
            if (stream != null) {
                step12.setDescription("Completed 12th standard in " + stream);
            }
            step12.setCompleted(true);
            steps.add(step12);
            
            // Also add 10th
            EducationPath.EducationStep step10 = new EducationPath.EducationStep();
            step10.setLevel("10th Standard");
            step10.setQualification("Secondary School Certificate (SSC)");
            step10.setDescription("Completed 10th standard education");
            step10.setDuration("2 years (Class 9-10)");
            step10.setEligibility("Completed Class 8");
            step10.setExams("Board Exams (CBSE/ICSE/State Board)");
            step10.setCompleted(true);
            steps.add(step10);
        }
        
        // If student is at Post Graduate level, show Graduate as preceding
        if (levelLower.contains("post graduate") || levelLower.contains("masters") || levelLower.contains("mba") || 
            levelLower.contains("m.tech") || levelLower.contains("mtech") || levelLower.contains("m.e")) {
            
            EducationPath.EducationStep stepGrad = new EducationPath.EducationStep();
            stepGrad.setLevel("Graduate");
            stepGrad.setQualification("Bachelor's Degree");
            stepGrad.setDescription("Completed undergraduate degree");
            stepGrad.setDuration("3-4 years");
            stepGrad.setEligibility("Completed 12th standard");
            stepGrad.setExams("Entrance Exams (JEE, NEET, etc.)");
            stepGrad.setCompleted(true);
            steps.add(stepGrad);
            
            // Add 12th and 10th
            EducationPath.EducationStep step12 = new EducationPath.EducationStep();
            step12.setLevel("12th Standard");
            step12.setQualification("Higher Secondary Certificate (HSC)");
            step12.setDescription("Completed 12th standard education");
            step12.setDuration("2 years (Class 11-12)");
            step12.setEligibility("Completed Class 10");
            step12.setExams("Board Exams");
            step12.setCompleted(true);
            steps.add(step12);
            
            EducationPath.EducationStep step10 = new EducationPath.EducationStep();
            step10.setLevel("10th Standard");
            step10.setQualification("Secondary School Certificate (SSC)");
            step10.setDescription("Completed 10th standard education");
            step10.setDuration("2 years (Class 9-10)");
            step10.setEligibility("Completed Class 8");
            step10.setExams("Board Exams");
            step10.setCompleted(true);
            steps.add(step10);
        }
        
        return steps;
    }
    
    /**
     * Generate next education steps (what student can pursue next)
     */
    private List<EducationPath.EducationStep> generateNextSteps(String currentLevel, String stream, 
                                                                 String interestedField, StudentProfile profile) {
        List<EducationPath.EducationStep> steps = new ArrayList<>();
        
        if (currentLevel == null) {
            return steps;
        }
        
        String levelLower = currentLevel.toLowerCase();
        
        // If student is at 10th level, show 12th options
        if (levelLower.contains("10th") || levelLower.contains("10")) {
            steps.addAll(generate12thOptions(stream, interestedField));
        }
        
        // If student is at 12th level, show graduate options
        if (levelLower.contains("12th") || levelLower.contains("12") || levelLower.contains("higher secondary")) {
            steps.addAll(generateGraduateOptions(stream, interestedField, profile));
        }
        
        // If student is at Graduate level, show post-graduate options
        if (levelLower.contains("graduate") || levelLower.contains("degree") || levelLower.contains("bachelor") || 
            levelLower.contains("b.tech") || levelLower.contains("btech") || levelLower.contains("b.e")) {
            steps.addAll(generatePostGraduateOptions(stream, interestedField, profile));
        }
        
        return steps;
    }
    
    /**
     * Generate 12th standard options
     */
    private List<EducationPath.EducationStep> generate12thOptions(String stream, String interestedField) {
        List<EducationPath.EducationStep> steps = new ArrayList<>();
        
        // Science Stream
        EducationPath.EducationStep science = new EducationPath.EducationStep();
        science.setLevel("12th Standard - Science");
        science.setQualification("Higher Secondary Certificate (HSC) - Science");
        science.setDescription("12th standard with Physics, Chemistry, Mathematics/Biology");
        science.setDuration("2 years (Class 11-12)");
        science.setEligibility("Completed 10th standard with minimum 50%");
        science.setExams("Board Exams (CBSE/ICSE/State Board)");
        science.setRecommended(interestedField != null && 
                               (interestedField.toLowerCase().contains("engineering") || 
                                interestedField.toLowerCase().contains("medical") ||
                                interestedField.toLowerCase().contains("science")));
        science.setReason("Opens doors to Engineering, Medical, and Science courses");
        steps.add(science);
        
        // Commerce Stream
        EducationPath.EducationStep commerce = new EducationPath.EducationStep();
        commerce.setLevel("12th Standard - Commerce");
        commerce.setQualification("Higher Secondary Certificate (HSC) - Commerce");
        commerce.setDescription("12th standard with Accountancy, Business Studies, Economics");
        commerce.setDuration("2 years (Class 11-12)");
        commerce.setEligibility("Completed 10th standard with minimum 50%");
        commerce.setExams("Board Exams (CBSE/ICSE/State Board)");
        commerce.setRecommended(interestedField != null && 
                               (interestedField.toLowerCase().contains("commerce") || 
                                interestedField.toLowerCase().contains("business") ||
                                interestedField.toLowerCase().contains("mba")));
        commerce.setReason("Ideal for pursuing Commerce, Business, and Management courses");
        steps.add(commerce);
        
        // Arts Stream
        EducationPath.EducationStep arts = new EducationPath.EducationStep();
        arts.setLevel("12th Standard - Arts");
        arts.setQualification("Higher Secondary Certificate (HSC) - Arts");
        arts.setDescription("12th standard with History, Political Science, Literature");
        arts.setDuration("2 years (Class 11-12)");
        arts.setEligibility("Completed 10th standard with minimum 50%");
        arts.setExams("Board Exams (CBSE/ICSE/State Board)");
        arts.setRecommended(interestedField != null && 
                          (interestedField.toLowerCase().contains("arts") || 
                           interestedField.toLowerCase().contains("humanities") ||
                           interestedField.toLowerCase().contains("law")));
        arts.setReason("Suitable for Arts, Humanities, Law, and Social Sciences");
        steps.add(arts);
        
        return steps;
    }
    
    /**
     * Generate graduate level options
     */
    private List<EducationPath.EducationStep> generateGraduateOptions(String stream, String interestedField, 
                                                                      StudentProfile profile) {
        List<EducationPath.EducationStep> steps = new ArrayList<>();
        
        // Engineering
        if (stream == null || stream.toLowerCase().contains("science") || 
            (interestedField != null && interestedField.toLowerCase().contains("engineering"))) {
            EducationPath.EducationStep btech = new EducationPath.EducationStep();
            btech.setLevel("Graduate - Engineering");
            btech.setQualification("B.Tech / B.E. (Bachelor of Technology/Engineering)");
            btech.setDescription("4-year engineering degree in various specializations");
            btech.setDuration("4 years");
            btech.setEligibility("12th Science with Physics, Chemistry, Mathematics");
            btech.setExams("JEE Main, JEE Advanced, State Entrance Exams");
            btech.setRecommended(true);
            btech.setReason("Based on your interest in Engineering");
            steps.add(btech);
        }
        
        // Medical
        if (stream == null || stream.toLowerCase().contains("science") || 
            (interestedField != null && interestedField.toLowerCase().contains("medical"))) {
            EducationPath.EducationStep mbbs = new EducationPath.EducationStep();
            mbbs.setLevel("Graduate - Medical");
            mbbs.setQualification("MBBS (Bachelor of Medicine, Bachelor of Surgery)");
            mbbs.setDescription("5.5-year medical degree program");
            mbbs.setDuration("5.5 years (4.5 years + 1 year internship)");
            mbbs.setEligibility("12th Science with Physics, Chemistry, Biology");
            mbbs.setExams("NEET UG");
            mbbs.setRecommended(interestedField != null && interestedField.toLowerCase().contains("medical"));
            mbbs.setReason("Based on your interest in Medical field");
            steps.add(mbbs);
        }
        
        // MBA/Business
        if (stream == null || stream.toLowerCase().contains("commerce") || 
            (interestedField != null && interestedField.toLowerCase().contains("mba"))) {
            EducationPath.EducationStep bba = new EducationPath.EducationStep();
            bba.setLevel("Graduate - Business");
            bba.setQualification("BBA (Bachelor of Business Administration)");
            bba.setDescription("3-year business administration degree");
            bba.setDuration("3 years");
            bba.setEligibility("12th standard (any stream)");
            bba.setExams("Entrance Exams (IPU CET, SET, etc.)");
            bba.setRecommended(interestedField != null && interestedField.toLowerCase().contains("mba"));
            bba.setReason("Foundation for MBA and Business careers");
            steps.add(bba);
        }
        
        // Law
        if (stream == null || stream.toLowerCase().contains("arts") || 
            (interestedField != null && interestedField.toLowerCase().contains("law"))) {
            EducationPath.EducationStep llb = new EducationPath.EducationStep();
            llb.setLevel("Graduate - Law");
            llb.setQualification("LLB (Bachelor of Laws)");
            llb.setDescription("3-year or 5-year law degree");
            llb.setDuration("3 years (after graduation) or 5 years (after 12th)");
            llb.setEligibility("12th standard (any stream) or Graduation");
            llb.setExams("CLAT, AILET, LSAT");
            llb.setRecommended(interestedField != null && interestedField.toLowerCase().contains("law"));
            llb.setReason("Based on your interest in Law");
            steps.add(llb);
        }
        
        return steps;
    }
    
    /**
     * Generate post-graduate options
     */
    private List<EducationPath.EducationStep> generatePostGraduateOptions(String stream, String interestedField, 
                                                                          StudentProfile profile) {
        List<EducationPath.EducationStep> steps = new ArrayList<>();
        
        // MBA
        EducationPath.EducationStep mba = new EducationPath.EducationStep();
        mba.setLevel("Post Graduate - Management");
        mba.setQualification("MBA (Master of Business Administration)");
        mba.setDescription("2-year management degree");
        mba.setDuration("2 years");
        mba.setEligibility("Graduation with minimum 50%");
        mba.setExams("CAT, XAT, MAT, GMAT");
        mba.setRecommended(interestedField != null && interestedField.toLowerCase().contains("mba"));
        mba.setReason("Based on your interest in Business and Management");
        steps.add(mba);
        
        // M.Tech
        if (stream == null || stream.toLowerCase().contains("engineering") || 
            (interestedField != null && interestedField.toLowerCase().contains("engineering"))) {
            EducationPath.EducationStep mtech = new EducationPath.EducationStep();
            mtech.setLevel("Post Graduate - Engineering");
            mtech.setQualification("M.Tech / M.E. (Master of Technology/Engineering)");
            mtech.setDescription("2-year engineering master's degree");
            mtech.setDuration("2 years");
            mtech.setEligibility("B.Tech/B.E. with minimum 60%");
            mtech.setExams("GATE");
            mtech.setRecommended(true);
            mtech.setReason("Advanced specialization in Engineering");
            steps.add(mtech);
        }
        
        // M.Sc
        EducationPath.EducationStep msc = new EducationPath.EducationStep();
        msc.setLevel("Post Graduate - Science");
        msc.setQualification("M.Sc (Master of Science)");
        msc.setDescription("2-year science master's degree");
        msc.setDuration("2 years");
        msc.setEligibility("B.Sc with minimum 50%");
        msc.setExams("Entrance Exams (varies by university)");
        msc.setRecommended(interestedField != null && interestedField.toLowerCase().contains("science"));
        msc.setReason("Advanced studies in Science");
        steps.add(msc);
        
        return steps;
    }
    
    /**
     * Generate recommended education path
     */
    private List<EducationPath.EducationStep> generateRecommendedPath(StudentProfile profile) {
        List<EducationPath.EducationStep> path = new ArrayList<>();
        
        String currentLevel = profile.getCurrentEducationLevel();
        String interestedField = profile.getInterestedField();
        
        if (currentLevel == null || interestedField == null) {
            return path;
        }
        
        String levelLower = currentLevel.toLowerCase();
        String fieldLower = interestedField.toLowerCase();
        
        // If at 12th level and interested in Engineering
        if (levelLower.contains("12th") && fieldLower.contains("engineering")) {
            EducationPath.EducationStep step1 = new EducationPath.EducationStep();
            step1.setLevel("B.Tech");
            step1.setQualification("Bachelor of Technology");
            step1.setDescription("4-year engineering degree");
            step1.setDuration("4 years");
            step1.setEligibility("12th Science with PCM");
            step1.setExams("JEE Main, JEE Advanced");
            step1.setRecommended(true);
            step1.setReason("Matches your interest in Engineering");
            path.add(step1);
            
            EducationPath.EducationStep step2 = new EducationPath.EducationStep();
            step2.setLevel("M.Tech");
            step2.setQualification("Master of Technology");
            step2.setDescription("2-year master's in engineering");
            step2.setDuration("2 years");
            step2.setEligibility("B.Tech with 60%");
            step2.setExams("GATE");
            step2.setRecommended(true);
            step2.setReason("Advanced specialization after B.Tech");
            path.add(step2);
        }
        
        // If at 12th level and interested in Medical
        if (levelLower.contains("12th") && fieldLower.contains("medical")) {
            EducationPath.EducationStep step1 = new EducationPath.EducationStep();
            step1.setLevel("MBBS");
            step1.setQualification("Bachelor of Medicine, Bachelor of Surgery");
            step1.setDescription("5.5-year medical degree");
            step1.setDuration("5.5 years");
            step1.setEligibility("12th Science with PCB");
            step1.setExams("NEET UG");
            step1.setRecommended(true);
            step1.setReason("Matches your interest in Medical field");
            path.add(step1);
        }
        
        // If at Graduate level and interested in MBA
        if ((levelLower.contains("graduate") || levelLower.contains("bachelor")) && fieldLower.contains("mba")) {
            EducationPath.EducationStep step1 = new EducationPath.EducationStep();
            step1.setLevel("MBA");
            step1.setQualification("Master of Business Administration");
            step1.setDescription("2-year management degree");
            step1.setDuration("2 years");
            step1.setEligibility("Graduation with 50%");
            step1.setExams("CAT, XAT, MAT");
            step1.setRecommended(true);
            step1.setReason("Matches your interest in Business and Management");
            path.add(step1);
        }
        
        return path;
    }
}

