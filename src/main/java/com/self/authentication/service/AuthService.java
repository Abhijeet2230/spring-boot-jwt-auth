package com.self.authentication.service;

import com.self.authentication.dto.LoginRequest;
import com.self.authentication.dto.LoginResponse;
import com.self.authentication.dto.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}
