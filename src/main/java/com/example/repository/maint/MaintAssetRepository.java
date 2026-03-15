package com.example.repository.maint;

import com.example.model.maint.MaintAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintAssetRepository extends JpaRepository<MaintAsset, Long> {
    List<MaintAsset> findByHotelId(Long hotelId);
    List<MaintAsset> findByAssetType(String assetType);
    List<MaintAsset> findByStatus(String status);
    List<MaintAsset> findByHotelIdAndStatus(Long hotelId, String status);
}
