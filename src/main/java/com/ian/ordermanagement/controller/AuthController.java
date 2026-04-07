package com.ian.ordermanagement.controller;

import com.ian.ordermanagement.dto.LoginRequestDTO;
import com.ian.ordermanagement.dto.LoginResponseDTO;
import com.ian.ordermanagement.entity.User;
import com.ian.ordermanagement.security.JwtUtil;
import com.ian.ordermanagement.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody @Valid LoginRequestDTO dto) {
        User user = authService.authenticate(dto);
        String token = JwtUtil.generateToken(user.getEmail());
        return new LoginResponseDTO(token);
    }
}