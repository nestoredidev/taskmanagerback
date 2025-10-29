package com.app.jwt_security.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PermissionDTO {
    Long id;

    @NotBlank(message = "El nombre es obligatorio")
    String name;
}
