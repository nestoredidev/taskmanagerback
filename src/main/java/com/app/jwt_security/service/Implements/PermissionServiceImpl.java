package com.app.jwt_security.service.Implements;

import com.app.jwt_security.DTO.PermissionDTO;
import com.app.jwt_security.entity.PermissionEntity;
import com.app.jwt_security.exception.ResourceAlreadyExistsException;
import com.app.jwt_security.exception.ResourceNotFoundException;
import com.app.jwt_security.mapper.PermissionMapper;
import com.app.jwt_security.repository.PermissionRepository;
import com.app.jwt_security.service.PermissionService;
import com.app.jwt_security.utils.pagination.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;

    @Override
    public PagedResponse<PermissionDTO> getAllPermissions(Pageable pageable) {
        Page<PermissionEntity> permissions = permissionRepository.findAll(pageable);

        if (permissions.getNumberOfElements() == 0) {
            return PagedResponse.empty(
                    permissions, 204, "No hay permisos disponibles"
            );
        }
        Page<PermissionDTO> permissionDTOPage = permissions.map(PermissionMapper::toDTO);
        return PagedResponse.fromPage(
                permissionDTOPage, 200, "Lista de permisos"
        );
    }

    @Override
    public PagedResponse<PermissionDTO> getPermissionById(Long id) {
        PermissionDTO permissionById = permissionRepository.findById(id)
                .map(PermissionMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Permiso no encontrado con id: " + id));
        return PagedResponse.single(
                permissionById,
                200,
                "Permiso encontrado con ID: " + id
        );
    }

    @Override
    public PagedResponse<PermissionDTO> getPermissionByName(String name) {
        PermissionEntity permissionByName = permissionRepository.findPermissionEntityByName(name);
        if (permissionByName == null) {
            throw new ResourceNotFoundException("Permiso no encontrado con nombre: " + name);
        }
        PermissionDTO permissionDTO = PermissionMapper.toDTO(permissionByName);
        return PagedResponse.single(
                permissionDTO,
                HttpStatus.OK.value(),
                "Permiso encontrado con nombre: " + name
        );
    }

    @Override
    public PagedResponse<PermissionDTO> createPermission(PermissionDTO permissionDTO) {
        PermissionEntity permissionByName = permissionRepository.findPermissionEntityByName(permissionDTO.getName());
        if (permissionByName != null) {
            throw new ResourceAlreadyExistsException("El permiso con nombre " + permissionDTO + " ya existe");
        }

        PermissionEntity newPermission = PermissionEntity.builder()
                .name(permissionDTO.getName())
                .build();
        PermissionEntity savedPermission = permissionRepository.save(newPermission);
        PermissionDTO permissionDTOs = PermissionMapper.toDTO(savedPermission);
        return PagedResponse.single(
                permissionDTOs,
                HttpStatus.CREATED.value(),
                "Permiso creado exitosamente"
        );
    }

    @Override
    public PagedResponse<PermissionDTO> updatePermission(Long id, PermissionDTO permissionDTO) {
        PermissionEntity existingPermission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permiso no encontrado con id: " + id));

        existingPermission.setName(permissionDTO.getName());

        PermissionEntity updatedPermission = permissionRepository.save(existingPermission);
        PermissionDTO updatedPermissionDTO = PermissionMapper.toDTO(updatedPermission);

        return PagedResponse.single(
                updatedPermissionDTO,
                HttpStatus.OK.value(),
                "Permiso actualizado exitosamente"
        );
    }

    @Override
    public String deletePermission(Long id) {
        PermissionEntity existingPermission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permiso no encontrado con id: " + id));
        permissionRepository.delete(existingPermission);
        return "Permiso eliminado exitosamente con id: " + id;
    }
}
