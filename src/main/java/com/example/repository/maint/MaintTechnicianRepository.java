package com.example.repository.maint;

import com.example.model.maint.MaintTechnician;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintTechnicianRepository extends JpaRepository<MaintTechnician, Long> {
    List<MaintTechnician> findByHotelId(Long hotelId);
    List<MaintTechnician> findByStatus(String status);
    List<MaintTechnician> findByTrade(String trade);
    List<MaintTechnician> findByOnboardingStatus(String onboardingStatus);
}
