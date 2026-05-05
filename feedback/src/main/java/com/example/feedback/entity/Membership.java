package com.example.feedback.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Membership {

    @Id
    @GeneratedValue
    private Long id;

    private Long userId;
    private Long groupId;

    private String role;
    private String joinedAt;
}
