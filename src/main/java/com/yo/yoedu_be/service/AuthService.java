package com.yo.yoedu_be.service;

import com.yo.yoedu_be.domain.entity.User;
import com.yo.yoedu_be.dto.auth.AuthResponse;
import com.yo.yoedu_be.dto.auth.CurrentUserResponse;
import com.yo.yoedu_be.dto.auth.LoginRequest;
import com.yo.yoedu_be.dto.auth.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    CurrentUserResponse me(String username);
    User findActiveUserByUsername(String username);
}
