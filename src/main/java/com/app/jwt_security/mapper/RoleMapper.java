package com.app.jwt_security.mapper;

import com.app.jwt_security.DTO.RoleDTO;
import com.app.jwt_security.entity.PermissionEntity;
import com.app.jwt_security.entity.RoleEntity;

import java.util.HashSet;
import java.util.stream.Collectors;

public class RoleMapper {

    public static RoleDTO toDTO(RoleEntity role) {
        if (role == null) {
            return null;
        }
        return RoleDTO.builder()
                .id(role.getId())
                .roleEnum(role.getRoleEnum())
                .permissions(role.getPermissions().stream()
                        .map(PermissionEntity::getName)
                        .collect(Collectors.toList()))
                .build();

    }

    public static RoleEntity toEntity(RoleDTO roleDTO) {
        if (roleDTO == null) {
            return null;
        }
        return RoleEntity.builder()
                .id(roleDTO.getId())
                .roleEnum(roleDTO.getRoleEnum())
                .permissions(new HashSet<>()) // Permissions should be set separately
                .build();
    }
}
