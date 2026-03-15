package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WorkOrderSkillReqRequest {

    @NotNull
    private Long workOrderId;

    @NotBlank
    private String skillCategory;

    private String minProficiency;
    private Boolean required;
}
