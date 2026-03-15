package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_work_order")
public class MaintWorkOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "work_order_id")
    private Long workOrderId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "wo_number", unique = true, length = 20)
    private String woNumber;

    @Column(name = "source", length = 20)
    private String source;

    @Column(name = "reported_by", length = 100)
    private String reportedBy;

    @Column(name = "asset_id")
    private Long assetId;

    @Column(name = "location_type", length = 20)
    private String locationType;

    @Column(name = "location_ref", length = 50)
    private String locationRef;

    @Column(name = "issue_category", length = 50)
    private String issueCategory;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "priority", length = 10)
    private String priority = "NORMAL";

    @Column(name = "status", length = 20)
    private String status = "OPEN";

    @Column(name = "assigned_to")
    private Long assignedTo;

    @Column(name = "assigned_at", columnDefinition = "TEXT")
    private LocalDateTime assignedAt;

    @Column(name = "assigned_by", length = 100)
    private String assignedBy;

    @Column(name = "scheduled_date", columnDefinition = "TEXT")
    private LocalDate scheduledDate;

    @Column(name = "scheduled_start", columnDefinition = "TEXT")
    private LocalDateTime scheduledStart;

    @Column(name = "started_at", columnDefinition = "TEXT")
    private LocalDateTime startedAt;

    @Column(name = "completed_at", columnDefinition = "TEXT")
    private LocalDateTime completedAt;

    @Column(name = "time_spent_minutes")
    private Integer timeSpentMinutes;

    @Column(name = "resolution_notes", columnDefinition = "TEXT")
    private String resolutionNotes;

    @Column(name = "verified_by", length = 100)
    private String verifiedBy;

    @Column(name = "verified_at", columnDefinition = "TEXT")
    private LocalDateTime verifiedAt;

    @Column(name = "sla_due_at", columnDefinition = "TEXT")
    private LocalDateTime slaDueAt;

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
