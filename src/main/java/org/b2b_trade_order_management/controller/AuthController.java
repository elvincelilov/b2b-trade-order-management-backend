package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.user.RegisterRequestDto;
import org.b2b_trade_order_management.dto.user.UserResponseDto;
import org.b2b_trade_order_management.dto.login.LoginRequestDto;
import org.b2b_trade_order_management.dto.login.LoginResponseDto;
import org.b2b_trade_order_management.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "B2B Authentication",
        description = "Authentication and registration operations for the B2B trade platform")
public class AuthController {

    private final AuthService authService;

    @Operation(
            summary = "Register new user",
            description = "Registers a new user (BUYER or SELLER) in the B2B trade platform"
    )
    @ApiResponse(responseCode = "200", description = "User registered successfully")
    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(
            @RequestBody @Valid RegisterRequestDto dto) {

        return ResponseEntity.ok(authService.register(dto));
    }

    @Operation(
            summary = "User login",
            description = "Authenticates user and returns JWT token"
    )
    @ApiResponse(responseCode = "200", description = "Login successful")
    @ApiResponse(responseCode = "401", description = "Invalid credentials")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @RequestBody LoginRequestDto dto) {

        return ResponseEntity.ok(authService.login(dto));
    }
}
