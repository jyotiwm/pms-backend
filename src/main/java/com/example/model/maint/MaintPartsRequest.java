package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_parts_request")
public class MaintPartsRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private Long requestId;

    @Column(name = "work_order_id")
    private Long workOrderId;

    @Column(name = "pm_execution_id")
    private Long pmExecutionId;

    @Column(name = "part_name", nullable = false, length = 200)
    private String partName;

    @Column(name = "part_number", length = 100)
    private String partNumber;

    @Column(name = "quantity_needed", nullable = false)
    private Double quantityNeeded;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "cost_estimate")
    private Double costEstimate;

    @Column(name = "status", length = 20)
    private String status = "REQUESTED";

    @Column(name = "requested_by")
    private Long requestedBy;

    @Column(name = "approved_by", length = 100)
    private String approvedBy;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
