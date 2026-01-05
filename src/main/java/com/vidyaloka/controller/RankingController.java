package com.vidyaloka.controller;

import com.vidyaloka.model.Ranking;
import com.vidyaloka.model.Ranking.RankingCategory;
import com.vidyaloka.service.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.Year;
import java.util.List;

@Controller
@RequestMapping("/rankings")
public class RankingController {

    @Autowired
    private RankingService rankingService;

    @GetMapping
    public String listRankings(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) String category,
            @RequestParam(required = false, defaultValue = "asc") String sort,
            Model model) {
        
        try {
            Integer currentYear = year != null ? year : Year.now().getValue();
            List<Ranking> rankings;

            if (category != null && !category.isEmpty()) {
                try {
                    RankingCategory rankingCategory = RankingCategory.valueOf(category.toUpperCase());
                    rankings = rankingService.getRankingsByYearAndCategory(currentYear, rankingCategory, sort);
                    if (rankings == null) {
                        rankings = new java.util.ArrayList<>();
                    }
                } catch (IllegalArgumentException e) {
                    rankings = rankingService.getAllRankings();
                    if (rankings == null) {
                        rankings = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    rankings = new java.util.ArrayList<>();
                }
            } else {
                try {
                    rankings = rankingService.getRankingsByYearAndCategory(currentYear, RankingCategory.OVERALL, sort);
                    if (rankings == null) {
                        rankings = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    rankings = new java.util.ArrayList<>();
                }
            }

            model.addAttribute("rankings", rankings);
            model.addAttribute("selectedYear", currentYear);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("selectedSort", sort);
            model.addAttribute("categories", RankingCategory.values());
            return "rankings";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(RankingController.class).error("Error loading rankings: {}", e.getMessage(), e);
            model.addAttribute("rankings", new java.util.ArrayList<>());
            model.addAttribute("selectedYear", year != null ? year : Year.now().getValue());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("selectedSort", sort);
            model.addAttribute("categories", RankingCategory.values());
            return "rankings";
        }
    }
}
