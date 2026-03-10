package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.Transport;
import com.dairy.trace.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/farm/transport")
public class TransportController {

    @Autowired
    private TransportService transportService;

    @PostMapping
    public Result<Transport> create(@Valid @RequestBody Transport transport, Authentication auth) {
        Long farmId = (Long) auth.getPrincipal();
        transport.setFarmId(farmId);
        return Result.success(transportService.create(transport));
    }

    @GetMapping
    public Result<List<Transport>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(transportService.getAll());
        }
        Long farmId = (Long) auth.getPrincipal();
        return Result.success(transportService.getByFarmId(farmId));
    }
}
