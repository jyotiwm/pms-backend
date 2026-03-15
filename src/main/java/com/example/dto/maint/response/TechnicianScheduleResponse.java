package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import lombok.Data;

@Data
public class TechnicianScheduleResponse {

    private Long scheduleId;
    private Long technicianId;
    private LocalDate workDate;
    private LocalTime shiftStart;
    private LocalTime shiftEnd;
    private Integer availableMinutes;
    private String status;
    private String notes;
    private LocalDateTime createdAt;
}
