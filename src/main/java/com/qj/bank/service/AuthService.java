package com.qj.bank.service;

import com.qj.bank.dto.AuthDtos.AuthResponse;
import com.qj.bank.dto.AuthDtos.LoginRequest;
import com.qj.bank.dto.AuthDtos.RegisterRequest;
import com.qj.bank.entity.User;
import com.qj.bank.exception.ApiException;
import com.qj.bank.repository.UserRepository;
import com.qj.bank.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwt;

    public AuthService(
            UserRepository users,
            PasswordEncoder encoder,
            AuthenticationManager authenticationManager,
            JwtService jwt
    ) {
        this.users = users;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwt = jwt;
    }

    public AuthResponse register(RegisterRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (users.existsByEmail(normalizedEmail)) {
            throw new ApiException("Email already exists");
        }

        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(normalizedEmail);
        user.setPassword(encoder.encode(request.password()));
        users.save(user);

        return new AuthResponse(jwt.generate(user.getEmail()), user.getName(), user.getEmail());
    }

    public AuthResponse login(LoginRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(normalizedEmail, request.password())
        );

        User user = users.findByEmail(normalizedEmail)
                .orElseThrow(() -> new ApiException("User not found"));

        return new AuthResponse(jwt.generate(user.getEmail()), user.getName(), user.getEmail());
    }
}
