package com.anusri.aicodereview.controller;


import com.anusri.aicodereview.dto.LoginRequest;
import com.anusri.aicodereview.dto.RegisterRequest;
import com.anusri.aicodereview.dto.UserResponse;
import com.anusri.aicodereview.entity.User;
import com.anusri.aicodereview.service.AuthService;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {


    private final AuthService authService;


    public AuthController(AuthService authService){
        this.authService = authService;
    }



    @PostMapping("/register")
    public UserResponse register(
            @RequestBody RegisterRequest request
    ){

        User user = authService.register(request);


        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );

    }



    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request
    ){

        return authService.login(request);

    }

}