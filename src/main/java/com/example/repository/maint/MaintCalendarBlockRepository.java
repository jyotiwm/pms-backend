package com.example.repository.maint;

import com.example.model.maint.MaintCalendarBlock;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintCalendarBlockRepository extends JpaRepository<MaintCalendarBlock, Long> {
    List<MaintCalendarBlock> findByHotelId(Long hotelId);
    List<MaintCalendarBlock> findByRoomNumber(String roomNumber);
    List<MaintCalendarBlock> findByStatus(String status);
    List<MaintCalendarBlock> findByHotelIdAndStatus(Long hotelId, String status);
    List<MaintCalendarBlock> findByWorkOrderId(Long workOrderId);
    List<MaintCalendarBlock> findByPmExecutionId(Long pmExecutionId);
}
