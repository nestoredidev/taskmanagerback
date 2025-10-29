package com.app.jwt_security.controller;

import com.app.jwt_security.DTO.RoleDTO;
import com.app.jwt_security.enums.RoleEnum;
import com.app.jwt_security.service.RoleService;
import com.app.jwt_security.utils.pagination.PagedResponse;
import com.app.jwt_security.utils.pagination.PaginationUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@PreAuthorize("hasRole('ADMIN')")
@RequestMapping("/api/v1/role")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @GetMapping("/all")
    public ResponseEntity<PagedResponse<RoleDTO>> getAllRoles(@Valid
                                                              @RequestParam(defaultValue = "0") int page,
                                                              @RequestParam(defaultValue = "10") int size,
                                                              @RequestParam(defaultValue = "id") String sortBy,
                                                              @RequestParam(defaultValue = "asc") String direction) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sortBy, direction);
        PagedResponse<RoleDTO> response = roleService.getAllRoles(pageable);
        return ResponseEntity.ok(PagedResponse.<RoleDTO>builder()
                .message("Lista de roles")
                .code(HttpStatus.OK.value())
                .content(response.getContent())
                .size(response.getSize())
                .page(response.getPage())
                .totalElements(response.getTotalElements())
                .first(response.getFirst())
                .last(response.getLast())
                .totalPages(response.getTotalPages())
                .hasPrevious(response.getHasPrevious())
                .hasNext(response.getHasNext())
                .build());

    }


    @PostMapping
    public ResponseEntity<RoleDTO> createRole(@RequestBody @Valid RoleDTO roleDTO) {
        PagedResponse<RoleDTO> response = roleService.createRole(roleDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response.getContent().get(0));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagedResponse<RoleDTO>> getRoleById(@PathVariable Long id) {
        PagedResponse<RoleDTO> response = roleService.getRoleById(id);
        return ResponseEntity.ok(
                PagedResponse.<RoleDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.OK.value())
                        .build()
        );
    }

    @GetMapping("/name/{roleName}")
    public ResponseEntity<PagedResponse<RoleDTO>> getRoleByName(@PathVariable RoleEnum roleName) {
        PagedResponse<RoleDTO> response = roleService.getRolesByName(roleName);
        return ResponseEntity.ok(
                PagedResponse.<RoleDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.OK.value())
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRole(@PathVariable Long id) {
        String delete = roleService.deleteRole(id);
        return ResponseEntity.ok(delete);
    }
}