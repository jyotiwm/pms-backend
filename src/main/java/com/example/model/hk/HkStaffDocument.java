package com.example.model.hk;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "hk_staff_documents")
public class HkStaffDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "document_id")
    private Long documentId;

    @Column(name = "staff_id", nullable = false)
    private Long staffId;

    @Column(name = "document_type", length = 50)
    private String documentType;

    @Column(name = "file_url", columnDefinition = "TEXT")
    private String fileUrl;

    @Column(name = "expiry_date", columnDefinition = "TEXT")
    private LocalDate expiryDate;

    @Column(name = "uploaded_at", updatable = false, columnDefinition = "TEXT")
    private LocalDateTime uploadedAt;

    @PrePersist
    protected void onCreate() {
        uploadedAt = LocalDateTime.now();
    }
}
