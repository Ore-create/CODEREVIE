package com.anusri.aicodereview.service;


import com.anusri.aicodereview.dto.LoginRequest;
import com.anusri.aicodereview.dto.RegisterRequest;
import com.anusri.aicodereview.entity.User;
import com.anusri.aicodereview.repository.UserRepository;
import com.anusri.aicodereview.util.JwtUtil;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil
    ){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }



    public User register(RegisterRequest request){

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );


        return userRepository.save(user);
    }




    public String login(LoginRequest request){

        User user =
                userRepository.findByEmail(request.getEmail())
                        .orElseThrow(
                                () -> new RuntimeException("User not found")
                        );


        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )){
            throw new RuntimeException("Invalid password");
        }


        return jwtUtil.generateToken(user.getEmail());

    }

}