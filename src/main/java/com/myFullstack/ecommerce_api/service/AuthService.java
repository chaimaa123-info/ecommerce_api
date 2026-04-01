package com.myFullstack.ecommerce_api.service;

import com.myFullstack.ecommerce_api.dto.request.LoginRequest;
import com.myFullstack.ecommerce_api.dto.request.RegisterRequest;
import com.myFullstack.ecommerce_api.dto.response.AuthResponse;

public interface AuthService {
AuthResponse register(RegisterRequest request);
AuthResponse login(LoginRequest request);
}