package com.app.jwt_security.controller;

import com.app.jwt_security.DTO.UserDto;
import com.app.jwt_security.service.UserService;
import com.app.jwt_security.utils.pagination.PagedResponse;
import com.app.jwt_security.utils.pagination.PaginationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<PagedResponse<UserDto>> getProfile(@PathVariable Long id) {
        PagedResponse<UserDto> profile = userService.getProfile(id);
        return ResponseEntity.ok(
                PagedResponse.<UserDto>builder()
                        .message(profile.getMessage())
                        .code(profile.getCode())
                        .content(profile.getContent())
                        .build()

        );
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PagedResponse<UserDto>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        Pageable pageable = PaginationUtils.createPageable(page, size, sortBy, direction);
        PagedResponse<UserDto> users = userService.getAllUsers(pageable);
        return ResponseEntity.ok(
                PagedResponse.<UserDto>builder()
                        .message(users.getMessage())
                        .code(users.getCode())
                        .content(users.getContent())
                        .size(users.getSize())
                        .page(users.getPage())
                        .totalElements(users.getTotalElements())
                        .first(users.getFirst())
                        .last(users.getLast())
                        .totalPages(users.getTotalPages())
                        .hasPrevious(users.getHasPrevious())
                        .hasNext(users.getHasNext())
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        String response = userService.deleteUser(id);
        return ResponseEntity.ok(response);
    }
}
