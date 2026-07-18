package com.anusri.aicodereview.service;

import com.anusri.aicodereview.entity.Review;
import com.anusri.aicodereview.repository.ReviewRepository;

import org.springframework.stereotype.Service;


@Service
public class ReviewService {


    private final ReviewRepository reviewRepository;


    public ReviewService(
            ReviewRepository reviewRepository
    ){
        this.reviewRepository = reviewRepository;
    }



    public Review analyzeCode(Review review){


        String feedback =
                "Issues detected: " +
                        "Avoid System.out.println in production. " +
                        "Improve variable naming, add exception handling, " +
                        "and optimise code.";


        review.setFeedback(feedback);

        review.setScore(75);


        return reviewRepository.save(review);

    }

}