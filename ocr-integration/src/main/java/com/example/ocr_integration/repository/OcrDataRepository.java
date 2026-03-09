package com.example.ocr_integration.repository;

import com.example.ocr_integration.entity.OcrData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OcrDataRepository extends JpaRepository<OcrData, Long> {
}
