package com.example.dto.maint.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PmChecklistResultRequest {

    @NotNull
    private Long executionId;

    @NotNull
    private Long itemId;

    private Boolean completed;
    private String resultNotes;
    private String photoUrl;
}
