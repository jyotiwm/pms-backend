package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OnboardingStepRequest {

    @NotNull
    private Long hotelId;

    @NotBlank
    private String stepName;

    private String stepDescription;
    private Boolean required;
    private Integer stepOrder;
    private Boolean active;
}
