package com.example.dto.hk.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Data
public class StaffZoneRequest {

    @NotNull(message = "Staff ID is required")
    private Long staffId;

    @NotNull(message = "Zone ID is required")
    private Long zoneId;

    private Long floorId;

    @NotNull(message = "Effective date is required")
    private LocalDate effectiveDate;

    private Boolean active;
}
