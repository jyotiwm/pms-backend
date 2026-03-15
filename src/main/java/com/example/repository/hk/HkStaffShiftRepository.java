package com.example.repository.hk;

import com.example.model.hk.HkStaffShift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HkStaffShiftRepository extends JpaRepository<HkStaffShift, Long> {
    List<HkStaffShift> findByStaffId(Long staffId);
}
