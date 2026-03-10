package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.Delivery;
import com.dairy.trace.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/logistics/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @PostMapping
    public Result<Delivery> create(@Valid @RequestBody Delivery delivery, Authentication auth) {
        Long logisticsId = (Long) auth.getPrincipal();
        delivery.setLogisticsId(logisticsId);
        return Result.success(deliveryService.create(delivery));
    }

    @GetMapping
    public Result<List<Delivery>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(deliveryService.getAll());
        }
        Long logisticsId = (Long) auth.getPrincipal();
        return Result.success(deliveryService.getByLogisticsId(logisticsId));
    }
}
