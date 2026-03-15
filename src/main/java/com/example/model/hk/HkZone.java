package com.example.model.hk;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "hk_zone")
public class HkZone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "zone_id")
    private Long zoneId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "zone_name", nullable = false, length = 50)
    private String zoneName;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Boolean active = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
