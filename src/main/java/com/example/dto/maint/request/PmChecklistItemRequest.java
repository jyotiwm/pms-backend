package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PmChecklistItemRequest {

    @NotNull
    private Long scheduleId;

    private Integer stepNumber;

    @NotBlank
    private String instruction;

    private Boolean required;
    private Boolean active;
}
