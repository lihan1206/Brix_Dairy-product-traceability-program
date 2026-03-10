package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.*;
import com.dairy.trace.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trace")
public class TraceController {

    @Autowired
    private ProductInfoService productInfoService;

    @Autowired
    private ProductionService productionService;

    @Autowired
    private QualityReportService qualityReportService;

    @Autowired
    private MilkSourceService milkSourceService;

    @Autowired
    private TransportService transportService;

    @Autowired
    private StorageService storageService;

    @Autowired
    private DeliveryService deliveryService;

    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("OK");
    }

    @GetMapping("/{qrCode}")
    public Result<Map<String, Object>> trace(@PathVariable String qrCode) {
        ProductInfo productInfo = productInfoService.getByQrCode(qrCode);
        if (productInfo == null) {
            return Result.error("二维码不存在");
        }

        String batchNumber = productInfo.getBatchNumber();
        
        Production production = productionService.getByBatchNumber(batchNumber);
        List<QualityReport> qualityReports = qualityReportService.getByBatchNumber(batchNumber);
        List<MilkSource> milkSources = milkSourceService.getByBatchNumber(batchNumber);
        List<Transport> transports = transportService.getByBatchNumber(batchNumber);
        List<Storage> storages = storageService.getByBatchNumber(batchNumber);
        List<Delivery> deliveries = deliveryService.getByBatchNumber(batchNumber);

        Map<String, Object> result = new HashMap<>();
        result.put("productInfo", productInfo);
        result.put("production", production);
        result.put("qualityReports", qualityReports);
        result.put("milkSources", milkSources);
        result.put("transports", transports);
        result.put("storages", storages);
        result.put("deliveries", deliveries);

        return Result.success(result);
    }
}
