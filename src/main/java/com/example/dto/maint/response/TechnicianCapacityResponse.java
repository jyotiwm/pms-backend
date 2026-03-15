package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class TechnicianCapacityResponse {

    private Long capacityId;
    private Long technicianId;
    private Double maxHoursPerDay;
    private Integer maxJobsPerDay;
    private Integer avgTravelBufferMin;
    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;
    private LocalDateTime createdAt;
}
