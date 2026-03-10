package com.dairy.trace.repository;

import com.dairy.trace.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    List<Delivery> findByLogisticsIdOrderByCreatedAtDesc(Long logisticsId);
    List<Delivery> findByBatchNumberOrderByCreatedAtDesc(String batchNumber);
}
