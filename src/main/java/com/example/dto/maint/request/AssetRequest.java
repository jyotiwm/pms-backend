package com.example.dto.maint.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Data
public class AssetRequest {

    @NotNull
    private Long hotelId;

    private String assetCode;

    @NotBlank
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
}
