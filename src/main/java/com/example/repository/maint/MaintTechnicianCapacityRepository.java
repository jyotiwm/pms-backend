package com.example.repository.maint;

import com.example.model.maint.MaintTechnicianCapacity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintTechnicianCapacityRepository extends JpaRepository<MaintTechnicianCapacity, Long> {
    List<MaintTechnicianCapacity> findByTechnicianId(Long technicianId);
}
