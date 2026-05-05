package com.example.feedback.dto;

import lombok.*;

@Getter @Setter
public class UserResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String role;
}
