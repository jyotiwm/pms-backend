package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class WorkOrderResponse {

    private Long workOrderId;
    private Long hotelId;
    private String woNumber;
    private String source;
    private String reportedBy;
    private Long assetId;
    private String locationType;
    private String locationRef;
    private String issueCategory;
    private String title;
    private String description;
    private String priority;
    private String status;
    private Long assignedTo;
    private LocalDateTime assignedAt;
    private String assignedBy;
    private LocalDate scheduledDate;
    private LocalDateTime scheduledStart;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer timeSpentMinutes;
    private String resolutionNotes;
    private String verifiedBy;
    private LocalDateTime verifiedAt;
    private LocalDateTime slaDueAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
