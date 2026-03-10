package com.dairy.trace.repository;

import com.dairy.trace.entity.ProductInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductInfoRepository extends JpaRepository<ProductInfo, Long> {
    List<ProductInfo> findByRetailerIdOrderByCreatedAtDesc(Long retailerId);
    Optional<ProductInfo> findByQrCode(String qrCode);
    Optional<ProductInfo> findByBatchNumber(String batchNumber);
}
