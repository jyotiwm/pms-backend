package com.example.repository.hk;

import com.example.model.hk.HkStaffZone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HkStaffZoneRepository extends JpaRepository<HkStaffZone, Long> {
    List<HkStaffZone> findByStaffId(Long staffId);
    List<HkStaffZone> findByZoneId(Long zoneId);
}
