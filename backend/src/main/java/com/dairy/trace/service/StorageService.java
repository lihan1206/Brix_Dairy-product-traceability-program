package com.dairy.trace.service;

import com.dairy.trace.entity.Storage;
import com.dairy.trace.repository.StorageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StorageService {

    private static final Logger logger = LoggerFactory.getLogger(StorageService.class);

    @Autowired
    private StorageRepository storageRepository;

    public Storage create(Storage storage) {
        logger.info("创建仓储信息: 批次号={}", storage.getBatchNumber());
        return storageRepository.save(storage);
    }

    public List<Storage> getByLogisticsId(Long logisticsId) {
        return storageRepository.findByLogisticsIdOrderByCreatedAtDesc(logisticsId);
    }

    public List<Storage> getByBatchNumber(String batchNumber) {
        return storageRepository.findByBatchNumberOrderByCreatedAtDesc(batchNumber);
    }

    public List<Storage> getAll() {
        return storageRepository.findAll();
    }
}
