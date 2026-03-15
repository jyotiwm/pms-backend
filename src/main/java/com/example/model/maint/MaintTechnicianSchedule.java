package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "maint_technician_schedule")
public class MaintTechnicianSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long scheduleId;

    @Column(name = "technician_id", nullable = false)
    private Long technicianId;

    @Column(name = "work_date", nullable = false, columnDefinition = "TEXT")
    private LocalDate workDate;

    @Column(name = "shift_start", columnDefinition = "TEXT")
    private LocalTime shiftStart;

    @Column(name = "shift_end", columnDefinition = "TEXT")
    private LocalTime shiftEnd;

    @Column(name = "available_minutes")
    private Integer availableMinutes;

    @Column(name = "status", length = 20)
    private String status = "SCHEDULED";

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
