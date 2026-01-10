package com.self.authentication.service;

import com.self.authentication.dto.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);
}
