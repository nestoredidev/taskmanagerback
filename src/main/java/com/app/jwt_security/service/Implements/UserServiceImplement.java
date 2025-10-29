package com.app.jwt_security.service.Implements;

import com.app.jwt_security.DTO.UserDto;
import com.app.jwt_security.entity.UserEntity;
import com.app.jwt_security.exception.ResourceNotFoundException;
import com.app.jwt_security.mapper.UserMapper;
import com.app.jwt_security.repository.UserRepository;
import com.app.jwt_security.service.UserService;
import com.app.jwt_security.utils.pagination.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImplement implements UserService {
    private final UserRepository userRepository;

    @Override
    public PagedResponse<UserDto> getProfile(Long id) {
        UserEntity profile = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + id));
        UserDto userDto = UserMapper.toDTO(profile);
        return PagedResponse.single(
                userDto, 200, "Perfil del usuario"
        );

    }

    @Override
    public PagedResponse<UserDto> getAllUsers(Pageable pageable) {
        Page<UserDto> users = userRepository.findAll(pageable)
                .map(UserMapper::toDTO);
        if (users.getNumberOfElements() == 0) {
            return PagedResponse.empty(
                    users, 204, "No hay usuarios disponibles"
            );
        }
        return PagedResponse.fromPage(
                users,
                200,
                "Lista de usuarios"
        );
    }

    @Override
    public PagedResponse<UserDto> updateUser(Long id, UserEntity userEntity) {
        return null;
    }

    @Override
    public String deleteUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + id));
        userRepository.delete(user);
        return "Usuario eliminado con exito";
    }
}
