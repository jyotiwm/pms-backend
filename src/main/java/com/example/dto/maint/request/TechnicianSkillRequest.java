package com.example.dto.maint.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Data
public class TechnicianSkillRequest {

    @NotNull
    private Long technicianId;
    private String skillCategory;
    private String skillName;
    private String proficiencyLevel;
    private Boolean certified;
    private String certNumber;
    private LocalDate certExpiry;
}
