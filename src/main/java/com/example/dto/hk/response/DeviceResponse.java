package com.example.dto.hk.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class DeviceResponse {

    private Long deviceId;
    private Long staffId;
    private String deviceType;
    private String deviceUuid;
    private LocalDateTime lastLogin;
    private LocalDateTime registeredAt;
}
