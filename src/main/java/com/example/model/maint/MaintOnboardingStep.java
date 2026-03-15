package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "maint_onboarding_step")
public class MaintOnboardingStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "step_id")
    private Long stepId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "step_name", nullable = false, length = 100)
    private String stepName;

    @Column(name = "step_description", columnDefinition = "TEXT")
    private String stepDescription;

    @Column(name = "required")
    private Boolean required = true;

    @Column(name = "step_order")
    private Integer stepOrder;

    @Column(name = "active")
    private Boolean active = true;
}
