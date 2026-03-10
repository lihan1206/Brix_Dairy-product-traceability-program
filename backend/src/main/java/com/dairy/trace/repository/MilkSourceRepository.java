package com.dairy.trace.repository;

import com.dairy.trace.entity.MilkSource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MilkSourceRepository extends JpaRepository<MilkSource, Long> {
    List<MilkSource> findByFarmIdOrderByCreatedAtDesc(Long farmId);
    List<MilkSource> findByBatchNumberOrderByCreatedAtDesc(String batchNumber);
}
