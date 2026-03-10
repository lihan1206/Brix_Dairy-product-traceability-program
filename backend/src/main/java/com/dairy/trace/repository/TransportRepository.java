package com.dairy.trace.repository;

import com.dairy.trace.entity.Transport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransportRepository extends JpaRepository<Transport, Long> {
    List<Transport> findByFarmIdOrderByCreatedAtDesc(Long farmId);
    List<Transport> findByBatchNumberOrderByCreatedAtDesc(String batchNumber);
}
