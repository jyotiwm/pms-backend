package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "maint_work_order_skill_req")
public class MaintWorkOrderSkillReq {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "req_id")
    private Long reqId;

    @Column(name = "work_order_id", nullable = false)
    private Long workOrderId;

    @Column(name = "skill_category", nullable = false, length = 50)
    private String skillCategory;

    @Column(name = "min_proficiency", length = 20)
    private String minProficiency;

    @Column(name = "required")
    private Boolean required = true;
}
