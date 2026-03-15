package com.example.repository.maint;

import com.example.model.maint.MaintSlaRule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintSlaRuleRepository extends JpaRepository<MaintSlaRule, Long> {
    List<MaintSlaRule> findByHotelId(Long hotelId);
    List<MaintSlaRule> findByPriority(String priority);
    List<MaintSlaRule> findByHotelIdAndActiveTrue(Long hotelId);
}
