package com.self.authentication.service.impl;

import com.self.authentication.dto.LoginRequest;
import com.self.authentication.dto.LoginResponse;
import com.self.authentication.dto.RegisterRequest;
import com.self.authentication.entity.User;
import com.self.authentication.exception.UserAlreadyExistsException;
import com.self.authentication.repository.UserRepository;
import com.self.authentication.security.JwtService;
import com.self.authentication.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;



    @Override
    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        // 1️⃣ Authenticate credentials (this triggers UserDetailsService)
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (AuthenticationException ex) {
            throw new BadCredentialsException("Invalid email or password");
        }



        // 2️⃣ Fetch user (safe now — authentication succeeded)
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // 3️⃣ Generate JWT
        String token = jwtService.generateToken(user.getEmail());

        // 4️⃣ Return response
        return new LoginResponse(
                token,
                "Bearer",
                jwtService.getExpirationMs()
        );
    }

}
