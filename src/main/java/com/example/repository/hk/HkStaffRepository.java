package com.example.repository.hk;

import com.example.model.hk.HkStaff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HkStaffRepository extends JpaRepository<HkStaff, Long> {
    List<HkStaff> findByStatus(String status);
    List<HkStaff> findByHotelId(Long hotelId);
}
