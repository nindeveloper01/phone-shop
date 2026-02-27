//package com.kinin.shop.phoneshop.config.security;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//@RequiredArgsConstructor
//public class UserServiceFakeImpl implements UserService {
//    private final PasswordEncoder passwordEncoder;
//
//    @Override
//    public Optional<AuthUser> findUserByUsername(String username) {
//        List<AuthUser> users = List.of(
//                // ADD THE ADMIN USER HERE
//                new AuthUser("admin", passwordEncoder.encode("123456"), RoleEnum.ADMIN.getAuthorities(), true, true, true, true),
//                new AuthUser("seyha", passwordEncoder.encode("seyha678"), RoleEnum.SALE.getAuthorities(), true, true, true, true),
//                new AuthUser("socheata", passwordEncoder.encode("socheata678"), RoleEnum.ADMIN.getAuthorities(), true, true, true, true)
//        );
//
//        return users.stream()
//                .filter(user -> user.getUsername().equals(username))
//                .findFirst();
//    }
//
//}