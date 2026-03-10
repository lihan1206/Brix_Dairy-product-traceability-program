package com.dairy.trace.service;

import com.dairy.trace.entity.ProductInfo;
import com.dairy.trace.repository.ProductInfoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductInfoService {

    private static final Logger logger = LoggerFactory.getLogger(ProductInfoService.class);

    @Autowired
    private ProductInfoRepository productInfoRepository;

    public ProductInfo create(ProductInfo productInfo) {
        if (productInfo.getQrCode() == null || productInfo.getQrCode().isEmpty()) {
            productInfo.setQrCode(UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        }
        
        logger.info("创建商品信息: 二维码={}, 批次号={}", productInfo.getQrCode(), productInfo.getBatchNumber());
        return productInfoRepository.save(productInfo);
    }

    public List<ProductInfo> getByRetailerId(Long retailerId) {
        return productInfoRepository.findByRetailerIdOrderByCreatedAtDesc(retailerId);
    }

    public ProductInfo getByQrCode(String qrCode) {
        return productInfoRepository.findByQrCode(qrCode).orElse(null);
    }

    public List<ProductInfo> getAll() {
        return productInfoRepository.findAll();
    }
}
