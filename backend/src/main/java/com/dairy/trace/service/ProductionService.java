package com.dairy.trace.service;

import com.dairy.trace.entity.Production;
import com.dairy.trace.repository.ProductionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductionService {

    private static final Logger logger = LoggerFactory.getLogger(ProductionService.class);

    @Autowired
    private ProductionRepository productionRepository;

    public Production create(Production production) {
        logger.info("创建生产信息: 批次号={}", production.getBatchNumber());
        
        if (productionRepository.findByBatchNumber(production.getBatchNumber()).isPresent()) {
            throw new IllegalArgumentException("批次号已存在");
        }
        
        return productionRepository.save(production);
    }

    public List<Production> getByFactoryId(Long factoryId) {
        return productionRepository.findByFactoryIdOrderByCreatedAtDesc(factoryId);
    }

    public Production getByBatchNumber(String batchNumber) {
        return productionRepository.findByBatchNumber(batchNumber).orElse(null);
    }

    public List<Production> getAll() {
        return productionRepository.findAll();
    }
}
