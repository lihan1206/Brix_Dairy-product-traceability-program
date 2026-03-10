package com.dairy.trace.repository;

import com.dairy.trace.entity.QualityReport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QualityReportRepository extends JpaRepository<QualityReport, Long> {
    List<QualityReport> findByFactoryIdOrderByCreatedAtDesc(Long factoryId);
    List<QualityReport> findByBatchNumberOrderByCreatedAtDesc(String batchNumber);
}
