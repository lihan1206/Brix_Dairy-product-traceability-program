package com.dairy.trace.service;

import com.dairy.trace.entity.MilkSource;
import com.dairy.trace.repository.MilkSourceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MilkSourceService {

    private static final Logger logger = LoggerFactory.getLogger(MilkSourceService.class);

    @Autowired
    private MilkSourceRepository milkSourceRepository;

    public MilkSource create(MilkSource milkSource) {
        logger.info("创建奶源信息: 奶牛编号={}", milkSource.getCowNumber());
        return milkSourceRepository.save(milkSource);
    }

    public List<MilkSource> getByFarmId(Long farmId) {
        return milkSourceRepository.findByFarmIdOrderByCreatedAtDesc(farmId);
    }

    public List<MilkSource> getByBatchNumber(String batchNumber) {
        return milkSourceRepository.findByBatchNumberOrderByCreatedAtDesc(batchNumber);
    }

    public List<MilkSource> getAll() {
        return milkSourceRepository.findAll();
    }
}
