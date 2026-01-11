package com.self.authentication.controller;

import com.self.authentication.dto.ApiResponse;
import com.self.authentication.dto.LoginRequest;
import com.self.authentication.dto.LoginResponse;
import com.self.authentication.dto.RegisterRequest;
import com.self.authentication.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/auth/public")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(@RequestBody RegisterRequest registerRequest) {


        authService.register(registerRequest);
        return ResponseEntity.ok( new ApiResponse<>( HttpStatus.CREATED.value(),
                "User registered successfully"));

    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @RequestBody LoginRequest request
    ) {
        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        HttpStatus.OK.value(),
                        "Login successful",
                        response
                )
        );
    }



}

