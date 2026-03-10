package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.Storage;
import com.dairy.trace.service.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/logistics/storage")
public class StorageController {

    @Autowired
    private StorageService storageService;

    @PostMapping
    public Result<Storage> create(@Valid @RequestBody Storage storage, Authentication auth) {
        Long logisticsId = (Long) auth.getPrincipal();
        storage.setLogisticsId(logisticsId);
        return Result.success(storageService.create(storage));
    }

    @GetMapping
    public Result<List<Storage>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(storageService.getAll());
        }
        Long logisticsId = (Long) auth.getPrincipal();
        return Result.success(storageService.getByLogisticsId(logisticsId));
    }
}
