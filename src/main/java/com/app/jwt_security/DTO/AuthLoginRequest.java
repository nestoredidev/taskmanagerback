package com.app.jwt_security.DTO;

import jakarta.validation.constraints.NotBlank;

public record AuthLoginRequest(
        @NotBlank(message = "El campo username no debe estar vacio")
        String username,

        @NotBlank(message = "El campo password no debe estar vacio")
        String password
) {
}
