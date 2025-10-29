package com.app.jwt_security.mapper;

import com.app.jwt_security.DTO.RoleDTO;
import com.app.jwt_security.DTO.UserDto;
import com.app.jwt_security.entity.UserEntity;

import java.util.Set;

public class UserMapper {

    public static UserDto toDTO(UserEntity userEntity) {
        if (userEntity == null) {
            return null;
        }
        return UserDto.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .role(RoleDTO.builder()
                        .id(userEntity.getRoles().stream().findFirst().map(role -> role.getId()).orElse(null))
                        .roleEnum(userEntity.getRoles().stream().findFirst().map(role -> role.getRoleEnum()).orElse(null))
                        .permissions(userEntity.getRoles().stream().findFirst()
                                .map(role -> role.getPermissions().stream().map(permission -> permission.getName()).toList())
                                .orElse(null))
                        .build())
                .build();
    }

    public static UserEntity toEntity(UserDto userDto) {
        if (userDto == null) {
            return null;
        }
        UserEntity userEntity = new UserEntity();
        userEntity.setId(userDto.getId());
        userEntity.setUsername(userDto.getUsername());
        userEntity.setRoles(Set.of());
        return userEntity;
    }
}
