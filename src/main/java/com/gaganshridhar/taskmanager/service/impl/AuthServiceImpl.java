package com.gaganshridhar.taskmanager.service.impl;

import com.gaganshridhar.taskmanager.dto.AuthResponse;
import com.gaganshridhar.taskmanager.dto.LoginRequest;
import com.gaganshridhar.taskmanager.dto.RegisterRequest;
import com.gaganshridhar.taskmanager.entity.User;
import com.gaganshridhar.taskmanager.repository.UserRepository;
import com.gaganshridhar.taskmanager.service.AuthService;
import com.gaganshridhar.taskmanager.exception.DuplicateUsernameException;
import com.gaganshridhar.taskmanager.exception.InvalidCredentialsException;
//import com.gaganshridhar.taskmanager.exception.ResourceNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthResponse register(RegisterRequest registerRequest) {

        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new DuplicateUsernameException("Username already exists");
        }

        User user = new User();

        user.setUsername(registerRequest.getUsername());

        user.setPassword(
            passwordEncoder.encode(registerRequest.getPassword())
        );

        userRepository.save(user);

        return new AuthResponse("Registration successful");
    }

    @Override
    public AuthResponse login(LoginRequest loginRequest) {

        User user = userRepository
                .findByUsername(loginRequest.getUsername())
                .orElse(null);

        if (user == null) {
            //return new AuthResponse("Invalid username or password");
            throw new InvalidCredentialsException("Invalid username or password");
        }

        if (!passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword())) {
            //return new AuthResponse("Invalid username or password");
            throw new InvalidCredentialsException("Invalid username or password");
        }

        return new AuthResponse("Login successful");
    }
}