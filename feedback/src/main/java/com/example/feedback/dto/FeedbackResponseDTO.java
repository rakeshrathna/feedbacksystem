package com.example.feedback.dto;

import lombok.*;

@Getter @Setter
public class FeedbackResponseDTO {

    private Long id;
    private Long receiverId;
    private Long groupId;
    private String message;
    private int rating;
    private String createdAt;
}
