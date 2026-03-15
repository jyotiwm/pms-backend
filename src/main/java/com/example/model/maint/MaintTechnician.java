package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_technician")
public class MaintTechnician {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "technician_id")
    private Long technicianId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "staff_id")
    private Long staffId;

    @Column(name = "employee_code", nullable = false, unique = true, length = 20)
    private String employeeCode;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "trade", length = 30)
    private String trade;

    @Column(name = "license_number", length = 50)
    private String licenseNumber;

    @Column(name = "license_expiry", columnDefinition = "TEXT")
    private LocalDate licenseExpiry;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "status", length = 20)
    private String status = "ACTIVE";

    @Column(name = "hire_date", columnDefinition = "TEXT")
    private LocalDate hireDate;

    @Column(name = "onboarding_status", length = 20)
    private String onboardingStatus = "PENDING";

    @Column(name = "onboarding_completed_at", columnDefinition = "TEXT")
    private LocalDateTime onboardingCompletedAt;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @Column(name = "updated_at", columnDefinition = "TEXT")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
