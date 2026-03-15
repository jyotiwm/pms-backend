package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class PmExecutionResponse {

    private Long executionId;
    private Long scheduleId;
    private Long hotelId;
    private Long assignedTo;
    private LocalDate plannedDate;
    private LocalDateTime actualStart;
    private LocalDateTime actualEnd;
    private Integer timeSpentMinutes;
    private String status;
    private Boolean checklistCompleted;
    private String overallResult;
    private String notes;
    private String approvedBy;
    private LocalDateTime approvedAt;
    private LocalDateTime createdAt;
}
