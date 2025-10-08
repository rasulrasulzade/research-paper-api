package com.company.researchpaperapi.controller;

import com.company.researchpaperapi.model.dto.request.AuthRequest;
import com.company.researchpaperapi.model.dto.response.AuthResponse;
import com.company.researchpaperapi.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse registerUser(@RequestBody AuthRequest authRequest) {
        System.out.println("AuthController.registerUser is called with: " + authRequest);
        return authService.registerUser(authRequest);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody @Valid AuthRequest authRequest) {
        return authService.loginUser(authRequest);
    }
}
