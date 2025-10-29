package com.app.jwt_security.service;

import com.app.jwt_security.DTO.UserDto;
import com.app.jwt_security.entity.UserEntity;
import com.app.jwt_security.utils.pagination.PagedResponse;
import org.springframework.data.domain.Pageable;

public interface UserService {
    PagedResponse<UserDto> getProfile(Long id);

    PagedResponse<UserDto> getAllUsers(Pageable pageable);

    PagedResponse<UserDto> updateUser(Long id, UserEntity userEntity);

    String deleteUser(Long id);

}
