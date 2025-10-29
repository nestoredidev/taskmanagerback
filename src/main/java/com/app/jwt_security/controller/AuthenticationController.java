package com.app.jwt_security.controller;

import com.app.jwt_security.DTO.*;
import com.app.jwt_security.service.UserDetailsServiceImpl;
import com.app.jwt_security.utils.pagination.PagedResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final UserDetailsServiceImpl userDetailsService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid AuthLoginRequest authLoginRequest) {
        AuthResponse authResponse = userDetailsService.loginUser(authLoginRequest);
        return ResponseEntity.ok(authResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody @Valid AuthCreateUserRequest authCreateUserRequest) {
        AuthResponse authResponse = userDetailsService.createUser(authCreateUserRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(authResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<AuthResponse> logout() {
        AuthResponse authResponse = userDetailsService.logoutUser();
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/validate-token")
    public ResponseEntity<AuthResponse> validateToken(@RequestHeader String token) {
        AuthResponse authResponse = userDetailsService.verifyToken(token);
        return ResponseEntity.ok(authResponse);
    }

    @GetMapping("/username")
    public ResponseEntity<PagedResponse<UserDto>> getUserByUsername(@RequestParam String username) {
        PagedResponse<UserDto> response = userDetailsService.getUserByName(username);
        return ResponseEntity.ok(
                PagedResponse.<UserDto>builder()
                        .message(response.getMessage())
                        .code(HttpStatus.OK.value())
                        .content(response.getContent())
                        .size(response.getSize())
                        .page(response.getPage())
                        .totalElements(response.getTotalElements())
                        .first(response.getFirst())
                        .last(response.getLast())
                        .totalPages(response.getTotalPages())
                        .hasPrevious(response.getHasPrevious())
                        .hasNext(response.getHasNext())
                        .build()
        );
    }

}
