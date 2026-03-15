package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_asset")
public class MaintAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asset_id")
    private Long assetId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "asset_code", unique = true, length = 20)
    private String assetCode;

    @Column(name = "asset_name", nullable = false, length = 100)
    private String assetName;

    @Column(name = "asset_type", length = 50)
    private String assetType;

    @Column(name = "location_type", length = 20)
    private String locationType;

    @Column(name = "location_ref", length = 50)
    private String locationRef;

    @Column(name = "manufacturer", length = 100)
    private String manufacturer;

    @Column(name = "model_number", length = 100)
    private String modelNumber;

    @Column(name = "serial_number", length = 100)
    private String serialNumber;

    @Column(name = "install_date", columnDefinition = "TEXT")
    private LocalDate installDate;

    @Column(name = "warranty_expiry", columnDefinition = "TEXT")
    private LocalDate warrantyExpiry;

    @Column(name = "last_serviced_at", columnDefinition = "TEXT")
    private LocalDate lastServicedAt;

    @Column(name = "next_service_due", columnDefinition = "TEXT")
    private LocalDate nextServiceDue;

    @Column(name = "status", length = 20)
    private String status = "OPERATIONAL";

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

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
