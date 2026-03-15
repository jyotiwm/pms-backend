package com.example.model.maint;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "maint_pm_checklist_result")
public class MaintPmChecklistResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "result_id")
    private Long resultId;

    @Column(name = "execution_id", nullable = false)
    private Long executionId;

    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Column(name = "completed")
    private Boolean completed = false;

    @Column(name = "result_notes", columnDefinition = "TEXT")
    private String resultNotes;

    @Column(name = "photo_url", columnDefinition = "TEXT")
    private String photoUrl;
}
