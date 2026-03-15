package com.example.dto.hk.response;

import java.time.LocalDate;
import lombok.Data;

@Data
public class StaffZoneResponse {

    private Long zoneAssignmentId;
    private Long staffId;
    private Long zoneId;
    private Long floorId;
    private LocalDate effectiveDate;
    private Boolean active;
}
