package com.example.dto.hk.response;

import java.time.LocalDateTime;
import java.time.LocalTime;
import lombok.Data;

@Data
public class ShiftResponse {

    private Long shiftId;
    private Long staffId;
    private String shiftName;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer workingMinutes;
    private LocalDateTime createdAt;
}
