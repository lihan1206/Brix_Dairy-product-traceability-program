package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.Production;
import com.dairy.trace.service.ProductionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/factory/production")
public class ProductionController {

    @Autowired
    private ProductionService productionService;

    @PostMapping
    public Result<Production> create(@Valid @RequestBody Production production, Authentication auth) {
        Long factoryId = (Long) auth.getPrincipal();
        production.setFactoryId(factoryId);
        return Result.success(productionService.create(production));
    }

    @GetMapping
    public Result<List<Production>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(productionService.getAll());
        }
        Long factoryId = (Long) auth.getPrincipal();
        return Result.success(productionService.getByFactoryId(factoryId));
    }
}
