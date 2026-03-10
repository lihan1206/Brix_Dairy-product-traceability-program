package com.dairy.trace.repository;

import com.dairy.trace.entity.Storage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StorageRepository extends JpaRepository<Storage, Long> {
    List<Storage> findByLogisticsIdOrderByCreatedAtDesc(Long logisticsId);
    List<Storage> findByBatchNumberOrderByCreatedAtDesc(String batchNumber);
}
