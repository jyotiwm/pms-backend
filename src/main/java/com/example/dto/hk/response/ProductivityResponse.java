package com.example.dto.hk.response;

import lombok.Data;

@Data
public class ProductivityResponse {

    private Long productivityId;
    private Long staffId;
    private Integer roomsPerShift;
    private Integer minutesPerShift;
    private Integer maxWorkloadMinutes;
    private String experienceLevel;
}
