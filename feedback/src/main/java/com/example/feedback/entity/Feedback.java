package com.example.feedback.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {

    @Id
    @GeneratedValue
    private Long id;

    private Long giverId;     
    private Long receiverId;
    private Long groupId;

    private String message;
    private int rating;
    private String createdAt;
}
