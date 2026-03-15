package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_pm_schedule")
public class MaintPmSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long scheduleId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "asset_id")
    private Long assetId;

    @Column(name = "asset_type_target", length = 50)
    private String assetTypeTarget;

    @Column(name = "schedule_name", nullable = false, length = 200)
    private String scheduleName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "required_skill", length = 50)
    private String requiredSkill;

    @Column(name = "frequency_type", length = 20)
    private String frequencyType;

    @Column(name = "frequency_value")
    private Integer frequencyValue;

    @Column(name = "day_of_week", length = 10)
    private String dayOfWeek;

    @Column(name = "day_of_month")
    private Integer dayOfMonth;

    @Column(name = "estimated_duration_min")
    private Integer estimatedDurationMin;

    @Column(name = "preferred_technician_id")
    private Long preferredTechnicianId;

    @Column(name = "requires_blockout")
    private Boolean requiresBlockout = false;

    @Column(name = "blockout_hours")
    private Integer blockoutHours = 2;

    @Column(name = "active")
    private Boolean active = true;

    @Column(name = "last_executed_at", columnDefinition = "TEXT")
    private LocalDate lastExecutedAt;

    @Column(name = "next_due_date", columnDefinition = "TEXT")
    private LocalDate nextDueDate;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
