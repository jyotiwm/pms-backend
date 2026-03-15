package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "maint_pm_checklist_item")
public class MaintPmChecklistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long itemId;

    @Column(name = "schedule_id", nullable = false)
    private Long scheduleId;

    @Column(name = "step_number")
    private Integer stepNumber;

    @Column(name = "instruction", nullable = false, columnDefinition = "TEXT")
    private String instruction;

    @Column(name = "required")
    private Boolean required = true;

    @Column(name = "active")
    private Boolean active = true;
}
