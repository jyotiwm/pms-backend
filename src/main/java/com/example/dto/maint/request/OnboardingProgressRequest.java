package com.example.dto.maint.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class OnboardingProgressRequest {

    @NotNull
    private Long technicianId;

    @NotNull
    private Long stepId;

    private String status;
    private LocalDateTime completedAt;
    private String completedBy;
    private String notes;
}
