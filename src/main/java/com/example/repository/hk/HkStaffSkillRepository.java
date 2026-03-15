package com.example.repository.hk;

import com.example.model.hk.HkStaffSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HkStaffSkillRepository extends JpaRepository<HkStaffSkill, Long> {
    List<HkStaffSkill> findByStaffId(Long staffId);
}
