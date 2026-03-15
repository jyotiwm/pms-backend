package com.example.dto.maint.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Data
public class TechnicianCapacityRequest {

    @NotNull
    private Long technicianId;
    private Double maxHoursPerDay;
    private Integer maxJobsPerDay;
    private Integer avgTravelBufferMin;

    @NotNull
    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;
}
