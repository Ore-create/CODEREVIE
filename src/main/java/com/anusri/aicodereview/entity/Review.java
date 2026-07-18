package com.anusri.aicodereview.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Data
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(columnDefinition = "TEXT")
    private String code;


    private String language;


    @Column(columnDefinition = "TEXT")
    private String feedback;


    private Integer score;


    private LocalDateTime createdAt;


    // Link review to user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @PrePersist
    public void onCreate(){
        createdAt = LocalDateTime.now();
    }
}