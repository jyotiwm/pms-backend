package com.example.dto.hk.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeviceRequest {

    @NotNull(message = "Staff ID is required")
    private Long staffId;

    private String deviceType;
    private String deviceUuid;
}
