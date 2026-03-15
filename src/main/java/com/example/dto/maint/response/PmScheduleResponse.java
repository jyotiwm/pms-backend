package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class PmScheduleResponse {

    private Long scheduleId;
    private Long hotelId;
    private Long assetId;
    private String assetTypeTarget;
    private String scheduleName;
    private String description;
    private String requiredSkill;
    private String frequencyType;
    private Integer frequencyValue;
    private String dayOfWeek;
    private Integer dayOfMonth;
    private Integer estimatedDurationMin;
    private Long preferredTechnicianId;
    private Boolean requiresBlockout;
    private Integer blockoutHours;
    private Boolean active;
    private LocalDate lastExecutedAt;
    private LocalDate nextDueDate;
    private LocalDateTime createdAt;
}
