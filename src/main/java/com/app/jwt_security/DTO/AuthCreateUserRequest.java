package com.app.jwt_security.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record AuthCreateUserRequest(
        @NotBlank(message = "El campo nombre no debe estar vacio")
        String username,

        @NotBlank(message = "El campo password no debe estar vacio")
        String password,

        @Valid
        AuthCreateRoleRequest roleRequest
) {
}
