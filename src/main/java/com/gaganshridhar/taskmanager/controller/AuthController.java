
package com.gaganshridhar.taskmanager.controller;

import com.gaganshridhar.taskmanager.dto.AuthResponse;
import com.gaganshridhar.taskmanager.dto.LoginRequest;
import com.gaganshridhar.taskmanager.dto.RegisterRequest;
import com.gaganshridhar.taskmanager.service.AuthService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody RegisterRequest registerRequest) {

        return authService.register(registerRequest);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest loginRequest) {

        return authService.login(loginRequest);
    }
}
