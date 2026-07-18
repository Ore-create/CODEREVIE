package com.anusri.aicodereview.security;

import com.anusri.aicodereview.entity.User;
import com.anusri.aicodereview.repository.UserRepository;
import com.anusri.aicodereview.util.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;


    public JwtAuthenticationFilter(
            JwtUtil jwtUtil,
            UserRepository userRepository
    ){
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {


        String authHeader = request.getHeader("Authorization");


        if(authHeader != null && authHeader.startsWith("Bearer ")){

            String token = authHeader.substring(7);


            try {

                String email = jwtUtil.extractEmail(token);


                User user = userRepository
                        .findByEmail(email)
                        .orElse(null);


                if(user != null){

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    user.getEmail(),
                                    null,
                                    null
                            );


                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(authentication);
                }


            } catch(Exception e){

                System.out.println("JWT ERROR: " + e.getMessage());

            }

        }


        filterChain.doFilter(request,response);
    }
}