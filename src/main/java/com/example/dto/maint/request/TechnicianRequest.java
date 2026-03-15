package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Data
public class TechnicianRequest {

    @NotNull
    private Long hotelId;
    private Long staffId;

    @NotBlank
    private String employeeCode;

    @NotBlank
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
    private String notes;
}
