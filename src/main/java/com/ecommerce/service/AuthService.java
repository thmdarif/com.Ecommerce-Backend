package com.ecommerce.service;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);
    AuthResponse authenticate(AuthRequest request);
}