package com.app.jwt_security.mapper;

import com.app.jwt_security.DTO.PermissionDTO;
import com.app.jwt_security.entity.PermissionEntity;

public class PermissionMapper {

    public static PermissionDTO toDTO(PermissionEntity permissionEntity) {
        if (permissionEntity == null) {
            return null;
        }
        return PermissionDTO.builder()
                .id(permissionEntity.getId())
                .name(permissionEntity.getName())
                .build();
    }

    public static PermissionEntity toEntity(PermissionDTO permissionDTO) {
        if (permissionDTO == null) {
            return null;
        }
        return PermissionEntity.builder()
                .id(permissionDTO.getId())
                .name(permissionDTO.getName())
                .build();
    }
}
