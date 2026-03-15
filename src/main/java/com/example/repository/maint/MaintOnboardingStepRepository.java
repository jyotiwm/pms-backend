package com.example.repository.maint;

import com.example.model.maint.MaintOnboardingStep;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintOnboardingStepRepository extends JpaRepository<MaintOnboardingStep, Long> {
    List<MaintOnboardingStep> findByHotelId(Long hotelId);
    List<MaintOnboardingStep> findByHotelIdAndActiveTrue(Long hotelId);
}
