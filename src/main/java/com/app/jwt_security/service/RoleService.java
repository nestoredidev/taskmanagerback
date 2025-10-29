package com.app.jwt_security.service;

import com.app.jwt_security.DTO.RoleDTO;
import com.app.jwt_security.enums.RoleEnum;
import com.app.jwt_security.utils.pagination.PagedResponse;
import org.springframework.data.domain.Pageable;


public interface RoleService {

    PagedResponse<RoleDTO> getAllRoles(Pageable pageable);

    PagedResponse<RoleDTO> getRolesByName(RoleEnum roleName);

    PagedResponse<RoleDTO> getRoleById(Long id);

    PagedResponse<RoleDTO> createRole(RoleDTO roleDTO);

    PagedResponse<RoleDTO> updateRole(Long id, RoleEnum roleEnum);

    String deleteRole(Long id);

}
