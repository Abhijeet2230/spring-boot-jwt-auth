package com.self.authentication.service;

import com.self.authentication.dto.LoginRequest;
import com.self.authentication.dto.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);

    void login(LoginRequest request);

}
