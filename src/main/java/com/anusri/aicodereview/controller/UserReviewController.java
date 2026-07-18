package com.anusri.aicodereview.controller;

import com.anusri.aicodereview.entity.Review;
import com.anusri.aicodereview.entity.User;
import com.anusri.aicodereview.repository.UserRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserReviewController {


    private final UserRepository userRepository;


    public UserReviewController(UserRepository userRepository){
        this.userRepository = userRepository;
    }



    @GetMapping("/{id}/reviews")
    public List<Review> getUserReviews(
            @PathVariable Long id
    ){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));


        return user.getReviews();
    }

}