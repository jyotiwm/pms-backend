package com.example.repository.maint;

import com.example.model.maint.MaintTechnicianSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintTechnicianScheduleRepository extends JpaRepository<MaintTechnicianSchedule, Long> {
    List<MaintTechnicianSchedule> findByTechnicianId(Long technicianId);
    List<MaintTechnicianSchedule> findByStatus(String status);
}
