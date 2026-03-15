package com.example.dto.hk.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ZoneResponse {

    private Long zoneId;
    private Long hotelId;
    private String zoneName;
    private String description;
    private Boolean active;
    private LocalDateTime createdAt;
}
