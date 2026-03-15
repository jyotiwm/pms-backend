package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_calendar_block")
public class MaintCalendarBlock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "block_id")
    private Long blockId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "block_type", length = 20)
    private String blockType;

    @Column(name = "room_number", length = 10)
    private String roomNumber;

    @Column(name = "asset_id")
    private Long assetId;

    @Column(name = "area_ref", length = 50)
    private String areaRef;

    @Column(name = "blocked_from", nullable = false, columnDefinition = "TEXT")
    private LocalDateTime blockedFrom;

    @Column(name = "blocked_to", nullable = false, columnDefinition = "TEXT")
    private LocalDateTime blockedTo;

    @Column(name = "reason", length = 200)
    private String reason;

    @Column(name = "work_order_id")
    private Long workOrderId;

    @Column(name = "pm_execution_id")
    private Long pmExecutionId;

    @Column(name = "status", length = 20)
    private String status = "ACTIVE";

    @Column(name = "blocked_by", length = 100)
    private String blockedBy;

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
