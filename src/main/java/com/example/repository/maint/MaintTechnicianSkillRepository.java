package com.example.repository.maint;

import com.example.model.maint.MaintTechnicianSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintTechnicianSkillRepository extends JpaRepository<MaintTechnicianSkill, Long> {
    List<MaintTechnicianSkill> findByTechnicianId(Long technicianId);
    List<MaintTechnicianSkill> findBySkillCategory(String skillCategory);
    List<MaintTechnicianSkill> findByTechnicianIdAndSkillCategory(Long technicianId, String skillCategory);
}
