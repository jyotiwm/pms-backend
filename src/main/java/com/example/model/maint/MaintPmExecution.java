package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_pm_execution")
public class MaintPmExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "execution_id")
    private Long executionId;

    @Column(name = "schedule_id", nullable = false)
    private Long scheduleId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "assigned_to", nullable = false)
    private Long assignedTo;

    @Column(name = "planned_date", nullable = false, columnDefinition = "TEXT")
    private LocalDate plannedDate;

    @Column(name = "actual_start", columnDefinition = "TEXT")
    private LocalDateTime actualStart;

    @Column(name = "actual_end", columnDefinition = "TEXT")
    private LocalDateTime actualEnd;

    @Column(name = "time_spent_minutes")
    private Integer timeSpentMinutes;

    @Column(name = "status", length = 20)
    private String status = "PLANNED";

    @Column(name = "checklist_completed")
    private Boolean checklistCompleted = false;

    @Column(name = "overall_result", length = 20)
    private String overallResult;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "approved_by", length = 100)
    private String approvedBy;

    @Column(name = "approved_at", columnDefinition = "TEXT")
    private LocalDateTime approvedAt;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
