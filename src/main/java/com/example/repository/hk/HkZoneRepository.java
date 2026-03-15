package com.example.repository.hk;

import com.example.model.hk.HkZone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HkZoneRepository extends JpaRepository<HkZone, Long> {
    List<HkZone> findByHotelId(Long hotelId);
}
