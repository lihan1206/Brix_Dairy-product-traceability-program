package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.MilkSource;
import com.dairy.trace.service.MilkSourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/farm/milk-source")
public class MilkSourceController {

    @Autowired
    private MilkSourceService milkSourceService;

    @PostMapping
    public Result<MilkSource> create(@Valid @RequestBody MilkSource milkSource, Authentication auth) {
        Long farmId = (Long) auth.getPrincipal();
        milkSource.setFarmId(farmId);
        return Result.success(milkSourceService.create(milkSource));
    }

    @GetMapping
    public Result<List<MilkSource>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(milkSourceService.getAll());
        }
        Long farmId = (Long) auth.getPrincipal();
        return Result.success(milkSourceService.getByFarmId(farmId));
    }
}
