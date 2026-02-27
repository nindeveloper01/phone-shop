package com.kinin.shop.phoneshop.config.security;

import com.kinin.shop.phoneshop.entity.User;
import com.kinin.shop.phoneshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Fetch the real user from DB
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // 2. Map Roles & Permissions to GrantedAuthorities
        // This logic assumes your Role entity has a name that matches RoleEnum
        Set<SimpleGrantedAuthority> authorities = user.getRoles().stream()
                .flatMap(role -> {
                    // Get permissions from your existing RoleEnum logic
                    RoleEnum roleEnum = RoleEnum.valueOf(role.getName());
                    return roleEnum.getAuthorities().stream();
                })
                .collect(Collectors.toSet());

        // 3. Return the AuthUser (your UserDetails implementation)
        return AuthUser.builder()
                .username(user.getUsername())
                .password(user.getPassword()) // Encrypted pass from DB
                .authorities(authorities)
                .accountNonExpired(user.isAccountNonExpired())
                .accountNonLocked(user.isAccountNonLocked())
                .credentialsNonExpired(user.isCredentialsNonExpired())
                .enabled(user.isEnabled())
                .build();
    }
}