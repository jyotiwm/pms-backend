package com.example.dto.hk.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class SkillResponse {

    private Long skillId;
    private Long staffId;
    private String skillType;
    private Boolean certified;
    private LocalDateTime createdAt;
}
