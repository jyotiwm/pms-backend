package com.example.dto.maint.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import lombok.Data;

@Data
public class TechnicianScheduleRequest {

    @NotNull
    private Long technicianId;

    @NotNull
    private LocalDate workDate;

    private LocalTime shiftStart;
    private LocalTime shiftEnd;
    private Integer availableMinutes;
    private String status;
    private String notes;
}
