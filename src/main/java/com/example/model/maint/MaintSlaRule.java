package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "maint_sla_rule")
public class MaintSlaRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id")
    private Long ruleId;

    @Column(name = "hotel_id", nullable = false)
    private Long hotelId;

    @Column(name = "priority", nullable = false, length = 10)
    private String priority;

    @Column(name = "issue_category", length = 50)
    private String issueCategory;

    @Column(name = "response_minutes", nullable = false)
    private Integer responseMinutes;

    @Column(name = "resolution_minutes", nullable = false)
    private Integer resolutionMinutes;

    @Column(name = "escalate_to", length = 100)
    private String escalateTo;

    @Column(name = "active")
    private Boolean active = true;
}
