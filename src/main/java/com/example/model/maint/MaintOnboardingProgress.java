package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_onboarding_progress")
public class MaintOnboardingProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "progress_id")
    private Long progressId;

    @Column(name = "technician_id", nullable = false)
    private Long technicianId;

    @Column(name = "step_id", nullable = false)
    private Long stepId;

    @Column(name = "status", length = 20)
    private String status = "PENDING";

    @Column(name = "completed_at", columnDefinition = "TEXT")
    private LocalDateTime completedAt;

    @Column(name = "completed_by", length = 100)
    private String completedBy;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
