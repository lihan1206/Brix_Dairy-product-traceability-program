package com.dairy.trace.repository;

import com.dairy.trace.entity.Production;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductionRepository extends JpaRepository<Production, Long> {
    List<Production> findByFactoryIdOrderByCreatedAtDesc(Long factoryId);
    Optional<Production> findByBatchNumber(String batchNumber);
}
