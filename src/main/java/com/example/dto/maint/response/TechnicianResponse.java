package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class TechnicianResponse {

    private Long technicianId;
    private Long hotelId;
    private Long staffId;
    private String employeeCode;
    private String firstName;
    private String lastName;
    private String trade;
    private String licenseNumber;
    private LocalDate licenseExpiry;
    private String phone;
    private String email;
    private String status;
    private LocalDate hireDate;
    private String onboardingStatus;
    private LocalDateTime onboardingCompletedAt;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
