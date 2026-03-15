package com.example.repository.maint;

import com.example.model.maint.MaintPmChecklistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintPmChecklistItemRepository extends JpaRepository<MaintPmChecklistItem, Long> {
    List<MaintPmChecklistItem> findByScheduleIdOrderByStepNumber(Long scheduleId);
}
