package com.dairy.trace.service;

import com.dairy.trace.entity.Delivery;
import com.dairy.trace.repository.DeliveryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliveryService {

    private static final Logger logger = LoggerFactory.getLogger(DeliveryService.class);

    @Autowired
    private DeliveryRepository deliveryRepository;

    public Delivery create(Delivery delivery) {
        logger.info("创建配送信息: 批次号={}", delivery.getBatchNumber());
        return deliveryRepository.save(delivery);
    }

    public List<Delivery> getByLogisticsId(Long logisticsId) {
        return deliveryRepository.findByLogisticsIdOrderByCreatedAtDesc(logisticsId);
    }

    public List<Delivery> getByBatchNumber(String batchNumber) {
        return deliveryRepository.findByBatchNumberOrderByCreatedAtDesc(batchNumber);
    }

    public List<Delivery> getAll() {
        return deliveryRepository.findAll();
    }
}
