package com.dairy.trace.service;

import com.dairy.trace.entity.Transport;
import com.dairy.trace.repository.TransportRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransportService {

    private static final Logger logger = LoggerFactory.getLogger(TransportService.class);

    @Autowired
    private TransportRepository transportRepository;

    public Transport create(Transport transport) {
        logger.info("创建运输信息: 批次号={}", transport.getBatchNumber());
        return transportRepository.save(transport);
    }

    public List<Transport> getByFarmId(Long farmId) {
        return transportRepository.findByFarmIdOrderByCreatedAtDesc(farmId);
    }

    public List<Transport> getByBatchNumber(String batchNumber) {
        return transportRepository.findByBatchNumberOrderByCreatedAtDesc(batchNumber);
    }

    public List<Transport> getAll() {
        return transportRepository.findAll();
    }
}
