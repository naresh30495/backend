package com.klu.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "feedbacks")
public class Feedback {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String year;
    private String semester;
    private String subject;
    private int rating; // 1 to 5
    private String comments;
}
