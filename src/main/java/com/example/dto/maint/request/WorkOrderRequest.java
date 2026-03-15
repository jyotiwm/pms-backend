package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class WorkOrderRequest {

    @NotNull
    private Long hotelId;

    private String woNumber;
    private String source;
    private String reportedBy;
    private Long assetId;
    private String locationType;
    private String locationRef;
    private String issueCategory;

    @NotBlank
    private String title;

    private String description;
    private String priority;
    private String status;
    private Long assignedTo;
    private String assignedBy;
    private LocalDateTime assignedAt;
    private LocalDate scheduledDate;
    private LocalDateTime scheduledStart;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer timeSpentMinutes;
    private String resolutionNotes;
    private String verifiedBy;
    private LocalDateTime verifiedAt;
    private LocalDateTime slaDueAt;
}
