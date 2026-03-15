package com.example.dto.hk.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Data
public class DocumentRequest {

    @NotNull(message = "Staff ID is required")
    private Long staffId;

    private String documentType;
    private String fileUrl;
    private LocalDate expiryDate;
}
