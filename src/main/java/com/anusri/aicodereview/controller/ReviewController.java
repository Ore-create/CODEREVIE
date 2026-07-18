package com.anusri.aicodereview.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/review")
@CrossOrigin(origins = "*")
public class ReviewController {

    @GetMapping
    public String reviewStatus() {
        return "AI Code Review Assistant API is running!";
    }

}