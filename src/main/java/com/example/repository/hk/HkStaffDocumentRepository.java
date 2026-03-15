package com.example.repository.hk;

import com.example.model.hk.HkStaffDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HkStaffDocumentRepository extends JpaRepository<HkStaffDocument, Long> {
    List<HkStaffDocument> findByStaffId(Long staffId);
}
