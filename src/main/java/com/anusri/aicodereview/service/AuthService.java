package com.anusri.aicodereview.service;

import com.anusri.aicodereview.dto.LoginRequest;
import com.anusri.aicodereview.dto.RegisterRequest;
import com.anusri.aicodereview.entity.User;
import org.springframework.stereotype.Service;

@Service
public class AuthService {


    public User register(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return user;
    }


    public String login(LoginRequest request) {

        return "Login successful (MVP mode)";
    }

}