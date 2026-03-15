package com.example.repository.hk;

import com.example.model.hk.HkStaffDevice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HkStaffDeviceRepository extends JpaRepository<HkStaffDevice, Long> {
    List<HkStaffDevice> findByStaffId(Long staffId);
}
