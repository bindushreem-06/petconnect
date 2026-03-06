package com.example.petconnect.auth;

import com.example.petconnect.idempotency.Idempotent;
import com.example.petconnect.service.AuthService;
import com.example.petconnect.utils.CommonResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public CommonResponse<?> login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/register")
    @Idempotent
    public CommonResponse<?> register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }
}