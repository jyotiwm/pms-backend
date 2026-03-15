package com.example.repository.hk;

import com.example.model.hk.HkStaffProductivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HkStaffProductivityRepository extends JpaRepository<HkStaffProductivity, Long> {
    List<HkStaffProductivity> findByStaffId(Long staffId);
}
