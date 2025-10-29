package com.app.jwt_security.service;

import com.app.jwt_security.DTO.PermissionDTO;
import com.app.jwt_security.utils.pagination.PagedResponse;
import org.springframework.data.domain.Pageable;

public interface PermissionService {

    PagedResponse<PermissionDTO> getAllPermissions(Pageable pageable);

    PagedResponse<PermissionDTO> getPermissionById(Long id);

    PagedResponse<PermissionDTO> getPermissionByName(String name);


    PagedResponse<PermissionDTO> createPermission(PermissionDTO permissionDTO);

    PagedResponse<PermissionDTO> updatePermission(Long id, PermissionDTO permissionDTO);

    String deletePermission(Long id);


}
