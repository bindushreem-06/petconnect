package com.example.petconnect.service;

import com.example.petconnect.auth.LoginRequest;
import com.example.petconnect.auth.LoginResponse;
import com.example.petconnect.auth.RegisterRequest;
import com.example.petconnect.utils.CommonResponse;

public interface AuthService {

    CommonResponse<LoginResponse> login(LoginRequest request);

    CommonResponse<String> register(RegisterRequest request);

}