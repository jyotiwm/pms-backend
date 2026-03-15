package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_technician_capacity")
public class MaintTechnicianCapacity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "capacity_id")
    private Long capacityId;

    @Column(name = "technician_id", nullable = false)
    private Long technicianId;

    @Column(name = "max_hours_per_day")
    private Double maxHoursPerDay = 8.0;

    @Column(name = "max_jobs_per_day")
    private Integer maxJobsPerDay = 10;

    @Column(name = "avg_travel_buffer_min")
    private Integer avgTravelBufferMin = 15;

    @Column(name = "effective_from", nullable = false, columnDefinition = "TEXT")
    private LocalDate effectiveFrom;

    @Column(name = "effective_to", columnDefinition = "TEXT")
    private LocalDate effectiveTo;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
