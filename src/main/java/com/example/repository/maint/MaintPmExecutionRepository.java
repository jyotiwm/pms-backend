package com.example.repository.maint;

import com.example.model.maint.MaintPmExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintPmExecutionRepository extends JpaRepository<MaintPmExecution, Long> {
    List<MaintPmExecution> findByScheduleId(Long scheduleId);
    List<MaintPmExecution> findByAssignedTo(Long technicianId);
    List<MaintPmExecution> findByStatus(String status);
    List<MaintPmExecution> findByHotelId(Long hotelId);
}
