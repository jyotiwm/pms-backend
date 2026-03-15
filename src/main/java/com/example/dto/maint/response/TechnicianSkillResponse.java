package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class TechnicianSkillResponse {

    private Long skillId;
    private Long technicianId;
    private String skillCategory;
    private String skillName;
    private String proficiencyLevel;
    private Boolean certified;
    private String certNumber;
    private LocalDate certExpiry;
    private LocalDateTime createdAt;
}
