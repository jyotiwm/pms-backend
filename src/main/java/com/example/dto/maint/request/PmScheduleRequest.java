package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Data
public class PmScheduleRequest {

    @NotNull
    private Long hotelId;

    private Long assetId;
    private String assetTypeTarget;

    @NotBlank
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
    private LocalDate nextDueDate;
}
