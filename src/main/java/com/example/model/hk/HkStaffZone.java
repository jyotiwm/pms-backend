package com.example.model.hk;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "hk_staff_zone")
public class HkStaffZone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "zone_assignment_id")
    private Long zoneAssignmentId;

    @Column(name = "staff_id", nullable = false)
    private Long staffId;

    @Column(name = "zone_id", nullable = false)
    private Long zoneId;

    @Column(name = "floor_id")
    private Long floorId;

    @Column(name = "effective_date", nullable = false, columnDefinition = "TEXT")
    private LocalDate effectiveDate;

    private Boolean active = true;
}
