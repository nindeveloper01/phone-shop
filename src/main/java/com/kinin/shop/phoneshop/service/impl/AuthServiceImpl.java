package com.kinin.shop.phoneshop.service.impl;

import com.kinin.shop.phoneshop.config.jwt.JwtUtil;
import com.kinin.shop.phoneshop.config.jwt.LoginRequest;
import com.kinin.shop.phoneshop.dto.AuthResponse;
import com.kinin.shop.phoneshop.dto.RegisterRequest;
import com.kinin.shop.phoneshop.dto.RegisterResponse;
import com.kinin.shop.phoneshop.entity.Role;
import com.kinin.shop.phoneshop.entity.User;
import com.kinin.shop.phoneshop.exception.ApiException;
import com.kinin.shop.phoneshop.repository.PermissionRepository;
import com.kinin.shop.phoneshop.repository.RoleRepository;
import com.kinin.shop.phoneshop.repository.UserRepository;
import com.kinin.shop.phoneshop.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    @Override
    public AuthResponse login(LoginRequest request) {
        // This line triggers CustomUserDetailsService.loadUserByUsername()
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        return AuthResponse.builder()
                .token(jwtUtil.generateToken(user))
                .username(user.getUsername())
                .authorities(authentication.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toSet()))
                .build();
    }

    @Override
    public RegisterResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        Role role = roleRepository.findByName("SALE")
                .orElseThrow(() -> new RuntimeException("Default role SALE not found"));

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAccountNonExpired(true);
        user.setAccountNonLocked(true);
        user.setCredentialsNonExpired(true);
        user.setEnabled(true);
        user.setRoles(Set.of(role));

        User saved = userRepository.save(user);

        return RegisterResponse.builder()
                .id(saved.getId())
                .username(saved.getUsername())
                .message("User registered successfully")
                .build();
    }
}
