package com.app.jwt_security.controller;

import com.app.jwt_security.DTO.PermissionDTO;
import com.app.jwt_security.service.PermissionService;
import com.app.jwt_security.utils.pagination.PagedResponse;
import com.app.jwt_security.utils.pagination.PaginationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

@RestController
@PreAuthorize("hasRole('ADMIN')")
@RequestMapping("/api/v1/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;

    @GetMapping("/all")
    public PagedResponse<PermissionDTO> gellAllPermissions(@RequestParam(defaultValue = "0") int page,
                                                           @RequestParam(defaultValue = "10") int size,
                                                           @RequestParam(defaultValue = "id") String sortBy,
                                                           @RequestParam(defaultValue = "asc") String direction) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sortBy, direction);
        PagedResponse<PermissionDTO> response = permissionService.getAllPermissions(pageable);
        return PagedResponse.<PermissionDTO>builder()
                .message(response.getMessage())
                .content(response.getContent())
                .code(HttpStatus.OK.value())
                .page(response.getPage())
                .size(response.getSize())
                .totalElements(response.getTotalElements())
                .totalPages(response.getTotalPages())
                .first(response.getFirst())
                .last(response.getLast())
                .hasNext(response.getHasNext())
                .hasPrevious(response.getHasPrevious())
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagedResponse<PermissionDTO>> getPermissionById(@PathVariable Long id) {

        PagedResponse<PermissionDTO> response = permissionService.getPermissionById(id);
        return ResponseEntity.ok(
                PagedResponse.<PermissionDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.OK.value())
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<PagedResponse<PermissionDTO>> createPermission(@RequestBody PermissionDTO permissionDTO) {
        PagedResponse<PermissionDTO> response = permissionService.createPermission(permissionDTO);
        return ResponseEntity.ok(
                PagedResponse.<PermissionDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.CREATED.value())
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagedResponse<PermissionDTO>> updatePermission(@PathVariable Long id,
                                                                         @RequestBody PermissionDTO permissionDTO) {
        PagedResponse<PermissionDTO> response = permissionService.updatePermission(id, permissionDTO);
        return ResponseEntity.ok(
                PagedResponse.<PermissionDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.OK.value())
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePermission(@PathVariable Long id) {
        String response = permissionService.deletePermission(id);
        return ResponseEntity.ok(response);
    }
}
