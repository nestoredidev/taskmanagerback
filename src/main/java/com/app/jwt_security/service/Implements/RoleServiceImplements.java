package com.app.jwt_security.service.Implements;

import com.app.jwt_security.DTO.PermissionDTO;
import com.app.jwt_security.DTO.RoleDTO;
import com.app.jwt_security.entity.PermissionEntity;
import com.app.jwt_security.entity.RoleEntity;
import com.app.jwt_security.enums.RoleEnum;
import com.app.jwt_security.exception.ResourceAlreadyExistsException;
import com.app.jwt_security.exception.ResourceNotFoundException;
import com.app.jwt_security.mapper.RoleMapper;
import com.app.jwt_security.repository.PermissionRepository;
import com.app.jwt_security.repository.RoleRepository;
import com.app.jwt_security.service.RoleService;
import com.app.jwt_security.utils.pagination.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImplements implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;


    @Override
    public PagedResponse<RoleDTO> getAllRoles(Pageable pageable) {
        Page<RoleEntity> role = roleRepository.findAll(pageable);
        if (role.getNumberOfElements() == 0) {
            return PagedResponse.empty(
                    role, 204, "No hay roles disponibles"
            );
        }
        Page<RoleDTO> roleDTOPage = role.map(RoleMapper::toDTO);
        return PagedResponse.fromPage(
                roleDTOPage, 200, "Lista de roles"
        );
    }

    @Override
    public PagedResponse<RoleDTO> getRolesByName(RoleEnum roleName) {
        RoleDTO roleByName = roleRepository.findRoleEntitiesByRoleEnum(roleName)
                .stream()
                .map(RoleMapper::toDTO)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with name: " + roleName));

        return PagedResponse.single(
                roleByName,
                200,
                "Role found with name: " + roleName
        );
    }

    @Override
    public PagedResponse<RoleDTO> getRoleById(Long id) {

        RoleDTO roleById = roleRepository.findById(id)
                .map(RoleMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));

        return PagedResponse.single(
                roleById,
                200,
                "Role found with ID: " + id
        );
    }

  @Override
  public PagedResponse<RoleDTO> createRole(RoleDTO roleDTO) {
      RoleDTO existingRole = roleRepository.findRoleEntitiesByRoleEnum(roleDTO.getRoleEnum())
              .stream()
              .map(RoleMapper::toDTO)
              .findFirst()
              .orElse(null);

      if (existingRole != null) {
          throw new ResourceAlreadyExistsException("El rol ya existe: " + roleDTO.getRoleEnum());
      }

      List<PermissionEntity> existingPermissions = permissionRepository.findPermissionEntitiesByNameIn(roleDTO.getPermissions());

      if (existingPermissions.size() != roleDTO.getPermissions().size()) {
          throw new ResourceNotFoundException("Algunos de los permisos no existen");
      }

      RoleEntity newRole = RoleEntity.builder()
              .roleEnum(roleDTO.getRoleEnum())
              .permissions(new HashSet<>(existingPermissions))
              .build();

      RoleEntity savedRole = roleRepository.save(newRole);
      RoleDTO newroleDTO = RoleMapper.toDTO(savedRole);
      return PagedResponse.single(
              newroleDTO,
              201,
              "Rol creado exitosamente"
      );
  }
    @Override
    public PagedResponse<RoleDTO> updateRole(Long id, RoleEnum roleEnum) {
        RoleEntity existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));

        if (roleRepository.existsByRoleEnum(roleEnum) && !existingRole.getRoleEnum().equals(roleEnum)) {
            return PagedResponse.<RoleDTO>builder()
                    .message("El rol ya existe: " + roleEnum)
                    .content(List.of())
                    .code(400)
                    .build();
        }

        existingRole.setRoleEnum(roleEnum);
        RoleEntity updatedRole = roleRepository.save(existingRole);
        RoleDTO roleDTO = RoleMapper.toDTO(updatedRole);

        return PagedResponse.single(
                roleDTO,
                200,
                "Rol actualizado exitosamente con id: " + id
        );
    }

    @Override
    public String deleteRole(Long id) {
        RoleEntity existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        roleRepository.delete(existingRole);
        return "Rol eliminado exitosamente con id: " + id;
    }
}
