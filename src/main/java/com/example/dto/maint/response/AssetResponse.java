package com.example.dto.maint.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class AssetResponse {

    private Long assetId;
    private Long hotelId;
    private String assetCode;
    private String assetName;
    private String assetType;
    private String locationType;
    private String locationRef;
    private String manufacturer;
    private String modelNumber;
    private String serialNumber;
    private LocalDate installDate;
    private LocalDate warrantyExpiry;
    private LocalDate lastServicedAt;
    private LocalDate nextServiceDue;
    private String status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
