package com.vidyaloka.controller;

import com.vidyaloka.model.Review;
import com.vidyaloka.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/institution/{institutionId}")
    public String institutionReviews(@PathVariable Long institutionId, Model model) {
        List<Review> reviews = reviewService.getReviewsByInstitution(institutionId);
        model.addAttribute("reviews", reviews);
        model.addAttribute("institutionId", institutionId);
        return "reviews/institution-reviews";
    }

    @PostMapping("/add")
    public String addReview(@RequestParam Long institutionId,
            @RequestParam Integer rating,
            @RequestParam String comment,
            @AuthenticationPrincipal UserDetails userDetails) {

        if (userDetails != null) {
            reviewService.addReview(institutionId, userDetails.getUsername(), rating, comment);
        }

        return "redirect:/institutions/" + institutionId + "#reviews";
    }
}
