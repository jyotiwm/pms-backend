package com.example.model.hk;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "hk_staff_productivity")
public class HkStaffProductivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "productivity_id")
    private Long productivityId;

    @Column(name = "staff_id", nullable = false)
    private Long staffId;

    @Column(name = "rooms_per_shift")
    private Integer roomsPerShift;

    @Column(name = "minutes_per_shift")
    private Integer minutesPerShift;

    @Column(name = "max_workload_minutes")
    private Integer maxWorkloadMinutes;

    @Column(name = "experience_level", length = 20)
    private String experienceLevel;
}
