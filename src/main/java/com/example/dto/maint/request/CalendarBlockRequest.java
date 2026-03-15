package com.example.dto.maint.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class CalendarBlockRequest {

    @NotNull
    private Long hotelId;

    private String blockType;
    private String roomNumber;
    private Long assetId;
    private String areaRef;

    @NotNull
    private LocalDateTime blockedFrom;

    @NotNull
    private LocalDateTime blockedTo;

    private String reason;
    private Long workOrderId;
    private Long pmExecutionId;
    private String status;
    private String blockedBy;
}
