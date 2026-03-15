package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SlaRuleRequest {

    @NotNull
    private Long hotelId;

    @NotBlank
    private String priority;

    private String issueCategory;

    @NotNull
    private Integer responseMinutes;

    @NotNull
    private Integer resolutionMinutes;

    private String escalateTo;
    private Boolean active;
}
