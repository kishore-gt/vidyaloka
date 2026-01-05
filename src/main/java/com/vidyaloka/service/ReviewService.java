package com.vidyaloka.service;

import com.vidyaloka.model.Institution;
import com.vidyaloka.model.Review;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.InstitutionRepository;
import com.vidyaloka.repository.ReviewRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private InstitutionRepository institutionRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Review> getReviewsByInstitution(Long institutionId) {
        return reviewRepository.findByInstitutionId(institutionId);
    }

    public Review addReview(Long institutionId, String username, Integer rating, String comment) {
        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(() -> new RuntimeException("Institution not found"));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Review review = new Review();
        review.setInstitution(institution);
        review.setUser(user);
        review.setRating(rating);
        review.setComment(comment);
        review.setCreatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }
}
