package com.vidyaloka.service;

import com.vidyaloka.model.Institution;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PredictorService {

    @Autowired
    private InstitutionService institutionService;

    public List<Institution> predictEngineeringColleges(String exam, Double score, String category) {
        List<Institution> allInstitutions = institutionService.getAllInstitutions();

        return allInstitutions.stream()
                .filter(inst -> inst.getType().name().contains("INSTITUTE") ||
                        inst.getType().name().contains("UNIVERSITY"))
                .filter(inst -> {
                    // Filter based on exam score and rating
                    if (exam.equalsIgnoreCase("JEE_MAIN") || exam.equalsIgnoreCase("JEE_ADVANCED")) {
                        // Higher score = better colleges
                        if (score >= 95) {
                            return inst.getRating() >= 4.5;
                        } else if (score >= 85) {
                            return inst.getRating() >= 4.0;
                        } else if (score >= 75) {
                            return inst.getRating() >= 3.5;
                        } else {
                            return inst.getRating() >= 3.0;
                        }
                    }
                    return true;
                })
                .sorted((a, b) -> {
                    // Sort by rating and placement
                    int ratingCompare = Double.compare(b.getRating(), a.getRating());
                    if (ratingCompare != 0)
                        return ratingCompare;
                    return Double.compare(b.getPlacementRate() != null ? b.getPlacementRate() : 0,
                            a.getPlacementRate() != null ? a.getPlacementRate() : 0);
                })
                .limit(20)
                .collect(Collectors.toList());
    }

    public List<Institution> predictMedicalColleges(String exam, Double score, String category) {
        List<Institution> allInstitutions = institutionService.getAllInstitutions();

        return allInstitutions.stream()
                .filter(inst -> inst.getType().name().contains("INSTITUTE") ||
                        inst.getName().toLowerCase().contains("medical") ||
                        inst.getName().toLowerCase().contains("aiims"))
                .filter(inst -> {
                    if (exam.equalsIgnoreCase("NEET")) {
                        if (score >= 650) {
                            return inst.getRating() >= 4.5;
                        } else if (score >= 550) {
                            return inst.getRating() >= 4.0;
                        } else if (score >= 450) {
                            return inst.getRating() >= 3.5;
                        } else {
                            return inst.getRating() >= 3.0;
                        }
                    }
                    return true;
                })
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .limit(20)
                .collect(Collectors.toList());
    }

    public List<Institution> predictMBAColleges(String exam, Double percentile, String category) {
        List<Institution> allInstitutions = institutionService.getAllInstitutions();

        return allInstitutions.stream()
                .filter(inst -> inst.getType().name().contains("INSTITUTE") ||
                        inst.getName().toLowerCase().contains("iim") ||
                        inst.getName().toLowerCase().contains("management"))
                .filter(inst -> {
                    if (exam.equalsIgnoreCase("CAT") || exam.equalsIgnoreCase("XAT") ||
                            exam.equalsIgnoreCase("MAT")) {
                        if (percentile >= 95) {
                            return inst.getRating() >= 4.5;
                        } else if (percentile >= 85) {
                            return inst.getRating() >= 4.0;
                        } else if (percentile >= 75) {
                            return inst.getRating() >= 3.5;
                        } else {
                            return inst.getRating() >= 3.0;
                        }
                    }
                    return true;
                })
                .sorted((a, b) -> {
                    int ratingCompare = Double.compare(b.getRating(), a.getRating());
                    if (ratingCompare != 0)
                        return ratingCompare;
                    return Double.compare(b.getHighestPackage() != null ? b.getHighestPackage() : 0,
                            a.getHighestPackage() != null ? a.getHighestPackage() : 0);
                })
                .limit(20)
                .collect(Collectors.toList());
    }

    public List<Institution> predictLawColleges(String exam, Double score, String category) {
        List<Institution> allInstitutions = institutionService.getAllInstitutions();

        return allInstitutions.stream()
                .filter(inst -> inst.getName().toLowerCase().contains("law") ||
                        inst.getType().name().contains("UNIVERSITY"))
                .filter(inst -> {
                    if (exam.equalsIgnoreCase("CLAT")) {
                        if (score >= 100) {
                            return inst.getRating() >= 4.5;
                        } else if (score >= 80) {
                            return inst.getRating() >= 4.0;
                        } else {
                            return inst.getRating() >= 3.5;
                        }
                    }
                    return true;
                })
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .limit(20)
                .collect(Collectors.toList());
    }

    public List<Institution> predictDesignColleges(String exam, Double score, String category) {
        List<Institution> allInstitutions = institutionService.getAllInstitutions();

        return allInstitutions.stream()
                .filter(inst -> inst.getName().toLowerCase().contains("design") ||
                        inst.getName().toLowerCase().contains("nift") ||
                        inst.getName().toLowerCase().contains("nid"))
                .filter(inst -> inst.getRating() >= 3.5)
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .limit(20)
                .collect(Collectors.toList());
    }

    public Map<String, Object> categorizePredictions(List<Institution> institutions, Double score) {
        Map<String, Object> result = new HashMap<>();
        List<Institution> ambitious = new ArrayList<>();
        List<Institution> moderate = new ArrayList<>();
        List<Institution> safe = new ArrayList<>();

        for (Institution inst : institutions) {
            if (inst.getRating() >= 4.5) {
                ambitious.add(inst);
            } else if (inst.getRating() >= 4.0) {
                moderate.add(inst);
            } else {
                safe.add(inst);
            }
        }

        result.put("ambitious", ambitious);
        result.put("moderate", moderate);
        result.put("safe", safe);
        return result;
    }
}
