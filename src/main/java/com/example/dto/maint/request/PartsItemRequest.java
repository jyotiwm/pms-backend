package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PartsItemRequest {

    private Long workOrderId;
    private Long pmExecutionId;

    @NotBlank
    private String partName;

    private String partNumber;

    @NotNull
    private Double quantityNeeded;

    private String unit;
    private Double costEstimate;
    private String status;
    private Long requestedBy;
    private String approvedBy;
}
