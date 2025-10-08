package com.company.researchpaperapi.service;

import com.company.researchpaperapi.model.dto.LoginDTO;
import com.company.researchpaperapi.model.dto.request.AuthRequest;
import com.company.researchpaperapi.model.dto.response.AuthResponse;
import com.company.researchpaperapi.model.entity.User;
import com.company.researchpaperapi.repository.UserRepository;
import com.company.researchpaperapi.util.JSONUtil;
import com.company.researchpaperapi.util.JwtUtil;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Value("${security.jwt.token.expire-length}")
    private long validityInMilliseconds;

    @Value("${security.login-file}")
    private String initialLoginFileName;

    @PostConstruct
    public void init() {
        try {
            LoginDTO loginDTO = JSONUtil.readFileToObject(initialLoginFileName, LoginDTO.class);
            saveUser(loginDTO.user());
        } catch (Exception e) {
            log.error("{} occurred while saving user from json file: {}", e.getClass().getName(), e.getMessage());
        }
    }

    public AuthResponse registerUser(AuthRequest authRequest) {
        if (userService.isUserExists(authRequest.username())) {
            throw new RuntimeException("This username is already taken");
        }
        saveUser(authRequest);
        final String jwt = jwtUtil.generateToken(authRequest.username());
        return new AuthResponse(jwt, validityInMilliseconds / 1000);
    }

    public AuthResponse loginUser(AuthRequest authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.username(), authRequest.password())
        );
        final UserDetails userDetails = userService.loadUserByUsername(authRequest.username());
        final String jwt = jwtUtil.generateToken(userDetails);
        return new AuthResponse(jwt, validityInMilliseconds / 1000);
    }

    private void saveUser(AuthRequest dto) {
        User user = User.builder()
                .username(dto.username())
                .password(passwordEncoder.encode(dto.password()))
                .build();
        userRepository.save(user);
        log.info("User with username: {} is saved", dto.username());
    }
}
