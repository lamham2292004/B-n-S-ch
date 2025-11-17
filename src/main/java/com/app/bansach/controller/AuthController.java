package com.app.bansach.controller;

import com.app.bansach.dto.Request.auth.LoginRequest;
import com.app.bansach.dto.Request.auth.RegisterRequest;
import com.app.bansach.dto.Response.ApiResponse;
import com.app.bansach.dto.Response.LoginResponse;
import com.app.bansach.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    /**
     * Đăng nhập
     */
    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.<LoginResponse>builder()
                .result(authService.login(request))
                .build();
    }

    /**
     * Đăng ký tài khoản CUSTOMER
     */
    @PostMapping("/register")
    public ApiResponse<LoginResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.<LoginResponse>builder()
                .result(authService.register(request))
                .message("Đăng ký thành công!")
                .build();
    }
}
