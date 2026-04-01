package com.myFullstack.ecommerce_api.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myFullstack.ecommerce_api.dto.request.LoginRequest;
import com.myFullstack.ecommerce_api.dto.request.RegisterRequest;
import com.myFullstack.ecommerce_api.dto.response.AuthResponse;
import com.myFullstack.ecommerce_api.entity.User;
import com.myFullstack.ecommerce_api.enums.Role;
import com.myFullstack.ecommerce_api.exception.ResourceNotFoundException;
import com.myFullstack.ecommerce_api.repository.UserRepository;
import com.myFullstack.ecommerce_api.security.JwtHelper;
import com.myFullstack.ecommerce_api.service.AuthService;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
private final UserRepository userRepository;
private final PasswordEncoder passwordEncoder;
private final JwtHelper jwtHelper;
private final AuthenticationManager authenticationManager;

@Override
public AuthResponse register(RegisterRequest request) {
    if (userRepository.existsByEmail(request.getEmail())) {
        throw new RuntimeException("Email already in use");
    }

    User user = User.builder()
            .name(request.getName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .role(Role.USER)
            .build();

    userRepository.save(user);
    String token = jwtHelper.generateToken(buildUserDetails(user));
    return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole().name());
}

@Override
public AuthResponse login(LoginRequest request) {
    authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    String token = jwtHelper.generateToken(buildUserDetails(user));
    return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole().name());
}

private UserDetails buildUserDetails(User user) {
    return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
    );
}
}