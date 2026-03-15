package com.example.repository.maint;

import com.example.model.maint.MaintWorkOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintWorkOrderRepository extends JpaRepository<MaintWorkOrder, Long> {
    List<MaintWorkOrder> findByHotelId(Long hotelId);
    List<MaintWorkOrder> findByStatus(String status);
    List<MaintWorkOrder> findByPriority(String priority);
    List<MaintWorkOrder> findByAssignedTo(Long technicianId);
    List<MaintWorkOrder> findByHotelIdAndStatus(Long hotelId, String status);
}
