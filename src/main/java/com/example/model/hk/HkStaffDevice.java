package com.example.model.hk;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "hk_staff_device")
public class HkStaffDevice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "device_id")
    private Long deviceId;

    @Column(name = "staff_id", nullable = false)
    private Long staffId;

    @Column(name = "device_type", length = 30)
    private String deviceType;

    @Column(name = "device_uuid", length = 100)
    private String deviceUuid;

    @Column(name = "last_login", columnDefinition = "TEXT")
    private LocalDateTime lastLogin;

    @Column(name = "registered_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime registeredAt;

    @PrePersist
    protected void onCreate() {
        registeredAt = LocalDateTime.now();
    }
}
