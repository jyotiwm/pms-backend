package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "maint_technician_skill")
public class MaintTechnicianSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "skill_id")
    private Long skillId;

    @Column(name = "technician_id", nullable = false)
    private Long technicianId;

    @Column(name = "skill_category", length = 50)
    private String skillCategory;

    @Column(name = "skill_name", length = 100)
    private String skillName;

    @Column(name = "proficiency_level", length = 20)
    private String proficiencyLevel;

    @Column(name = "certified")
    private Boolean certified = false;

    @Column(name = "cert_number", length = 50)
    private String certNumber;

    @Column(name = "cert_expiry", columnDefinition = "TEXT")
    private LocalDate certExpiry;

    @Column(name = "created_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
