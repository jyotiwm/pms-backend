package com.example.repository.maint;

import com.example.model.maint.MaintPmSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintPmScheduleRepository extends JpaRepository<MaintPmSchedule, Long> {
    List<MaintPmSchedule> findByHotelId(Long hotelId);
    List<MaintPmSchedule> findByAssetId(Long assetId);
    List<MaintPmSchedule> findByActiveTrue();
    List<MaintPmSchedule> findByHotelIdAndActiveTrue(Long hotelId);
}
