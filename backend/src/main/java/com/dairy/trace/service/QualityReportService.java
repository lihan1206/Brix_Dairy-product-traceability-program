package com.dairy.trace.service;

import com.dairy.trace.entity.QualityReport;
import com.dairy.trace.repository.QualityReportRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QualityReportService {

    private static final Logger logger = LoggerFactory.getLogger(QualityReportService.class);

    @Autowired
    private QualityReportRepository qualityReportRepository;

    public QualityReport create(QualityReport report) {
        logger.info("创建质检报告: 批次号={}", report.getBatchNumber());
        return qualityReportRepository.save(report);
    }

    public List<QualityReport> getByFactoryId(Long factoryId) {
        return qualityReportRepository.findByFactoryIdOrderByCreatedAtDesc(factoryId);
    }

    public List<QualityReport> getByBatchNumber(String batchNumber) {
        return qualityReportRepository.findByBatchNumberOrderByCreatedAtDesc(batchNumber);
    }

    public List<QualityReport> getAll() {
        return qualityReportRepository.findAll();
    }
}
