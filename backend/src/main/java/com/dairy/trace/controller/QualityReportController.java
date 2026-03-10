package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.QualityReport;
import com.dairy.trace.service.QualityReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/factory/quality-report")
public class QualityReportController {

    @Autowired
    private QualityReportService qualityReportService;

    @PostMapping
    public Result<QualityReport> create(@Valid @RequestBody QualityReport report, Authentication auth) {
        Long factoryId = (Long) auth.getPrincipal();
        report.setFactoryId(factoryId);
        return Result.success(qualityReportService.create(report));
    }

    @GetMapping
    public Result<List<QualityReport>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(qualityReportService.getAll());
        }
        Long factoryId = (Long) auth.getPrincipal();
        return Result.success(qualityReportService.getByFactoryId(factoryId));
    }
}
