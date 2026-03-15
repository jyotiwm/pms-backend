package com.example.dto.maint.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class PmExecutionRequest {

    @NotNull
    private Long scheduleId;

    @NotNull
    private Long hotelId;

    @NotNull
    private Long assignedTo;

    @NotNull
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
}
