package com.example.repository.maint;

import com.example.model.maint.MaintPartsRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintPartsRequestRepository extends JpaRepository<MaintPartsRequest, Long> {
    List<MaintPartsRequest> findByWorkOrderId(Long workOrderId);
    List<MaintPartsRequest> findByPmExecutionId(Long pmExecutionId);
    List<MaintPartsRequest> findByStatus(String status);
    List<MaintPartsRequest> findByRequestedBy(Long technicianId);
}
