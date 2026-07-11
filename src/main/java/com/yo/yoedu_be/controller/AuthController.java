package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.dto.auth.AuthResponse;
import com.yo.yoedu_be.dto.auth.CurrentUserResponse;
import com.yo.yoedu_be.dto.auth.LoginRequest;
import com.yo.yoedu_be.dto.auth.RegisterRequest;
import com.yo.yoedu_be.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest request){
        return ApiResponse.success("Login success!", authService.login(request));
    }

    @PostMapping("/register")
    public ApiResponse<AuthResponse> register(@Valid @RequestBody RegisterRequest request){
        return ApiResponse.success("Register success!", authService.register(request));
    }
    @GetMapping("/me")
    public ApiResponse<CurrentUserResponse> me(Authentication authentication){
        return ApiResponse.success(authService.me(authentication.getName()));
    }
}
