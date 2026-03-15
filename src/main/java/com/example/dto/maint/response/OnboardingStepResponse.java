package com.example.dto.maint.response;

import lombok.Data;

@Data
public class OnboardingStepResponse {

    private Long stepId;
    private Long hotelId;
    private String stepName;
    private String stepDescription;
    private Boolean required;
    private Integer stepOrder;
    private Boolean active;
}
