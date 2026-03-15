package com.example.dto.hk.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SkillRequest {

    @NotNull(message = "Staff ID is required")
    private Long staffId;

    @NotBlank(message = "Skill type is required")
    private String skillType;

    private Boolean certified;
}
