package com.app.jwt_security.DTO;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder("id,username, message,token,status")
public record AuthResponse(
        String id,
        String role,
        String username,
        String message,
        String token,
        Boolean status
) {
}
