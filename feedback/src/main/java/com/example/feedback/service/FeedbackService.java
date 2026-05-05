package com.example.feedback.service;

import com.example.feedback.dto.*;
import com.example.feedback.entity.Feedback;
import com.example.feedback.repository.FeedbackRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepo feedbackRepo;

    public Feedback giveFeedback(Feedback feedback) {
        feedback.setCreatedAt(java.time.LocalDateTime.now().toString());
        return feedbackRepo.save(feedback);
    }
    public List<FeedbackResponseDTO> getUserFeedback(Long userId) {

        return feedbackRepo.findAll()
                .stream()
                .filter(f -> f.getReceiverId().equals(userId))
                .map(this::toUserDTO)
                .toList();
    }
    public List<FeedbackAdminDTO> getAdminFeedback() {

        return feedbackRepo.findAll()
                .stream()
                .map(this::toAdminDTO)
                .toList();
    }
    private FeedbackResponseDTO toUserDTO(Feedback f) {
        FeedbackResponseDTO dto = new FeedbackResponseDTO();
        dto.setId(f.getId());
        dto.setReceiverId(f.getReceiverId());
        dto.setGroupId(f.getGroupId());
        dto.setMessage(f.getMessage());
        dto.setRating(f.getRating());
        dto.setCreatedAt(f.getCreatedAt());
        return dto;
    }
    private FeedbackAdminDTO toAdminDTO(Feedback f) {
        FeedbackAdminDTO dto = new FeedbackAdminDTO();
        dto.setId(f.getId());
        dto.setGiverId(f.getGiverId());
        dto.setReceiverId(f.getReceiverId());
        dto.setGroupId(f.getGroupId());
        dto.setMessage(f.getMessage());
        dto.setRating(f.getRating());
        dto.setCreatedAt(f.getCreatedAt());
        return dto;
         
    }
}