package com.example.feedback.controller;
import com.example.feedback.dto.*;
import com.example.feedback.entity.Feedback;
import com.example.feedback.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    @PostMapping("/give")
    public Feedback giveFeedback(@RequestBody Feedback feedback) {
        return feedbackService.giveFeedback(feedback);
    }
    @GetMapping("/user/{id}")
    public List<FeedbackResponseDTO> getUserFeedback(@PathVariable Long id) {
        return feedbackService.getUserFeedback(id);
    }  
    @GetMapping("/admin")
    public List<FeedbackAdminDTO> getAdminFeedback() {
        return feedbackService.getAdminFeedback();
    }
}

