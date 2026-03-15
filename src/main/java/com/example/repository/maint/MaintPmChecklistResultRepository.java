package com.example.repository.maint;

import com.example.model.maint.MaintPmChecklistResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintPmChecklistResultRepository extends JpaRepository<MaintPmChecklistResult, Long> {
    List<MaintPmChecklistResult> findByExecutionId(Long executionId);
    List<MaintPmChecklistResult> findByItemId(Long itemId);
}
