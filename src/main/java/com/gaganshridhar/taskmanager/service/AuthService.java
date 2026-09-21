package com.gaganshridhar.taskmanager.service;

import com.gaganshridhar.taskmanager.dto.AuthResponse;
import com.gaganshridhar.taskmanager.dto.LoginRequest;
import com.gaganshridhar.taskmanager.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest registerRequest);

    AuthResponse login(LoginRequest loginRequest);

}