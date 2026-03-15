package com.example.dto.hk.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class DocumentResponse {

    private Long documentId;
    private Long staffId;
    private String documentType;
    private String fileUrl;
    private LocalDate expiryDate;
    private LocalDateTime uploadedAt;
}
