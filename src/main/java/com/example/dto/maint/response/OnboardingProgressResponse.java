package com.example.dto.maint.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class OnboardingProgressResponse {

    private Long progressId;
    private Long technicianId;
    private Long stepId;
    private String status;
    private LocalDateTime completedAt;
    private String completedBy;
    private String notes;
}
