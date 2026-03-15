package com.example.dto.maint.response;

import lombok.Data;

@Data
public class PmChecklistResultResponse {

    private Long resultId;
    private Long executionId;
    private Long itemId;
    private Boolean completed;
    private String resultNotes;
    private String photoUrl;
}
