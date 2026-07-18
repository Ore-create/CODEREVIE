package com.anusri.aicodereview.controller;

import com.anusri.aicodereview.entity.Review;
import com.anusri.aicodereview.entity.User;
import com.anusri.aicodereview.repository.UserRepository;
import com.anusri.aicodereview.service.ReviewService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserRepository userRepository;


    public ReviewController(
            ReviewService reviewService,
            UserRepository userRepository
    ) {
        this.reviewService = reviewService;
        this.userRepository = userRepository;
    }


    @PostMapping("/analyze")
    public ResponseEntity<?> analyze(
            @RequestBody Review review,
            Authentication authentication
    ) {

        if (authentication == null) {
            return ResponseEntity
                    .status(401)
                    .body("JWT missing or invalid");
        }


        String email = authentication.getName();


        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        review.setUser(user);


        Review savedReview = reviewService.analyzeCode(review);


        return ResponseEntity.ok(savedReview);
    }
}