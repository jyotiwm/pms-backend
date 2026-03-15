package com.example.dto.maint.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class PartsItemResponse {

    private Long requestId;
    private Long workOrderId;
    private Long pmExecutionId;
    private String partName;
    private String partNumber;
    private Double quantityNeeded;
    private String unit;
    private Double costEstimate;
    private String status;
    private Long requestedBy;
    private String approvedBy;
    private LocalDateTime createdAt;
}
