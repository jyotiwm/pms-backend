package com.example.model.hk;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "hk_staff_shift")
public class HkStaffShift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shift_id")
    private Long shiftId;

    @Column(name = "staff_id", nullable = false)
    private Long staffId;

    @Column(name = "shift_name", nullable = false, length = 50)
    private String shiftName;

    @Column(name = "start_time", nullable = false, columnDefinition = "TEXT")
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false, columnDefinition = "TEXT")
    private LocalTime endTime;

    @Column(name = "working_minutes")
    private Integer workingMinutes;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
