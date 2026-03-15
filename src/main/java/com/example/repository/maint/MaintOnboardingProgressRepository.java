package com.example.repository.maint;

import com.example.model.maint.MaintOnboardingProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintOnboardingProgressRepository extends JpaRepository<MaintOnboardingProgress, Long> {
    List<MaintOnboardingProgress> findByTechnicianId(Long technicianId);
    List<MaintOnboardingProgress> findByStepId(Long stepId);
}
