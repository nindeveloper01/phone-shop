package com.kinin.shop.phoneshop.service;

import com.kinin.shop.phoneshop.config.jwt.LoginRequest;
import com.kinin.shop.phoneshop.dto.AuthResponse;
import com.kinin.shop.phoneshop.dto.RegisterRequest;
import com.kinin.shop.phoneshop.dto.RegisterResponse;

public interface AuthService {
    AuthResponse login(LoginRequest loginRequest);

    RegisterResponse register(RegisterRequest registerRequest);
}
