package com.app.jwt_security.DTO;

import com.app.jwt_security.entity.PermissionEntity;
import com.app.jwt_security.enums.RoleEnum;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RoleDTO {

    private Long id;

    @NotNull
    private RoleEnum roleEnum;

    private List<String> permissions;
}
