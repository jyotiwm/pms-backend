package com.example.dto.maint.response;

import lombok.Data;

@Data
public class PmChecklistItemResponse {

    private Long itemId;
    private Long scheduleId;
    private Integer stepNumber;
    private String instruction;
    private Boolean required;
    private Boolean active;
}
