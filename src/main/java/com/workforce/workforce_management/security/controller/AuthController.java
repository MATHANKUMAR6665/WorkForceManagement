package com.workforce.workforce_management.security.controller;

import com.workforce.workforce_management.security.dto.LoginRequestDTO;
import com.workforce.workforce_management.security.dto.LoginResponseDTO;
import com.workforce.workforce_management.security.dto.RegisterRequestDTO;
import com.workforce.workforce_management.security.dto.RegisterResponseDTO;
import com.workforce.workforce_management.security.service.AuthenticationService;
import com.workforce.workforce_management.security.service.UserRegistrationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRegistrationService registrationService;
    private final AuthenticationService authenticationService;
    public AuthController(UserRegistrationService registrationService,AuthenticationService authenticationService) {
        this.registrationService = registrationService;
        this.authenticationService=authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDTO> register(
            @Valid @RequestBody RegisterRequestDTO dto) {

        RegisterResponseDTO response = registrationService.register(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO dto) {

        LoginResponseDTO response = authenticationService.login(dto);

        return ResponseEntity.ok(response);
    }
}