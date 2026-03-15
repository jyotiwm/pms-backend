package com.example.dto.hk.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductivityRequest {

    @NotNull(message = "Staff ID is required")
    private Long staffId;

    private Integer roomsPerShift;
    private Integer minutesPerShift;
    private Integer maxWorkloadMinutes;
    private String experienceLevel;
}
