package com.example.dto.maint.response;

import lombok.Data;

@Data
public class WorkOrderSkillReqResponse {

    private Long reqId;
    private Long workOrderId;
    private String skillCategory;
    private String minProficiency;
    private Boolean required;
}
