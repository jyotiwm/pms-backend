package com.example.dto.hk.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class StaffResponse {

    private Long staffId;
    private Long hotelId;
    private String employeeCode;
    private String firstName;
    private String lastName;
    private String gender;
    private String phone;
    private String email;
    private String role;
    private String employmentType;
    private LocalDate hireDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
