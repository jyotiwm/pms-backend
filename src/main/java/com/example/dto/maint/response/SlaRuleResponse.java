package com.example.dto.maint.response;

import lombok.Data;

@Data
public class SlaRuleResponse {

    private Long ruleId;
    private Long hotelId;
    private String priority;
    private String issueCategory;
    private Integer responseMinutes;
    private Integer resolutionMinutes;
    private String escalateTo;
    private Boolean active;
}
