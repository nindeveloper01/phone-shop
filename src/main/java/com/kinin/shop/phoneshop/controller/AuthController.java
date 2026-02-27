package com.kinin.shop.phoneshop.controller;

import com.kinin.shop.phoneshop.config.jwt.LoginRequest;
import com.kinin.shop.phoneshop.dto.AuthResponse;
import com.kinin.shop.phoneshop.dto.RegisterRequest;
import com.kinin.shop.phoneshop.dto.RegisterResponse;
import com.kinin.shop.phoneshop.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login") // This matches the /login in your URL
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest registerRequest) {
        return authService.register(registerRequest);
    }
}
