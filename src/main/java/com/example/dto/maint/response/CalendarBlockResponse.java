package com.example.dto.maint.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class CalendarBlockResponse {

    private Long blockId;
    private Long hotelId;
    private String blockType;
    private String roomNumber;
    private Long assetId;
    private String areaRef;
    private LocalDateTime blockedFrom;
    private LocalDateTime blockedTo;
    private String reason;
    private Long workOrderId;
    private Long pmExecutionId;
    private String status;
    private String blockedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
