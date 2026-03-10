package com.dairy.trace.controller;

import com.dairy.trace.common.Result;
import com.dairy.trace.dto.LoginRequest;
import com.dairy.trace.dto.LoginResponse;
import com.dairy.trace.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        return Result.success(authService.login(request));
    }
}
