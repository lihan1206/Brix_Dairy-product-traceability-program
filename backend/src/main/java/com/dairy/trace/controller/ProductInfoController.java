package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.entity.ProductInfo;
import com.dairy.trace.service.ProductInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/retailer/product")
public class ProductInfoController {

    @Autowired
    private ProductInfoService productInfoService;

    @PostMapping
    public Result<ProductInfo> create(@Valid @RequestBody ProductInfo productInfo, Authentication auth) {
        Long retailerId = (Long) auth.getPrincipal();
        productInfo.setRetailerId(retailerId);
        return Result.success(productInfoService.create(productInfo));
    }

    @GetMapping
    public Result<List<ProductInfo>> getList(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return Result.success(productInfoService.getAll());
        }
        Long retailerId = (Long) auth.getPrincipal();
        return Result.success(productInfoService.getByRetailerId(retailerId));
    }
}
