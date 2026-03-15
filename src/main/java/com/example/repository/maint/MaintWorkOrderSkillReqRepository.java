package com.example.repository.maint;

import com.example.model.maint.MaintWorkOrderSkillReq;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintWorkOrderSkillReqRepository extends JpaRepository<MaintWorkOrderSkillReq, Long> {
    List<MaintWorkOrderSkillReq> findByWorkOrderId(Long workOrderId);
}
