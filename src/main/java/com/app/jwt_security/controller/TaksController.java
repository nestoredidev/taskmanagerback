package com.app.jwt_security.controller;

import com.app.jwt_security.DTO.TaskDTO;
import com.app.jwt_security.service.TaskService;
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
@RequestMapping("/api/v1/task")
@RequiredArgsConstructor
public class TaksController {

    private final TaskService taskService;

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<PagedResponse<TaskDTO>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction

    ) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sortBy, direction);
        PagedResponse<TaskDTO> tasks = taskService.getAllTasks(pageable);
        return ResponseEntity.ok(
                PagedResponse.<TaskDTO>builder()
                        .message(tasks.getMessage())
                        .code(HttpStatus.OK.value())
                        .content(tasks.getContent())
                        .size(tasks.getSize())
                        .page(tasks.getPage())
                        .totalElements(tasks.getTotalElements())
                        .first(tasks.getFirst())
                        .last(tasks.getLast())
                        .totalPages(tasks.getTotalPages())
                        .hasPrevious(tasks.getHasPrevious())
                        .hasNext(tasks.getHasNext())
                        .build()
        );

    }


    @GetMapping("/by-user/{userId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<PagedResponse<TaskDTO>> getTasksByUserId(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Pageable pageable = PaginationUtils.createPageable(page, size, sortBy, direction);
        PagedResponse<TaskDTO> tasks = taskService.getTasksByUserId(userId, pageable);
        return ResponseEntity.ok(
                PagedResponse.<TaskDTO>builder()
                        .message(tasks.getMessage())
                        .code(HttpStatus.OK.value())
                        .content(tasks.getContent())
                        .size(tasks.getSize())
                        .page(tasks.getPage())
                        .totalElements(tasks.getTotalElements())
                        .first(tasks.getFirst())
                        .last(tasks.getLast())
                        .totalPages(tasks.getTotalPages())
                        .hasPrevious(tasks.getHasPrevious())
                        .hasNext(tasks.getHasNext())
                        .build()
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<PagedResponse<TaskDTO>> getTaskById(@PathVariable Long id) {
        PagedResponse<TaskDTO> response = taskService.getTaskById(id);
        return ResponseEntity.ok(
                PagedResponse.<TaskDTO>builder()
                        .message(response.getMessage())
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
                        .build()
        );
    }

    @GetMapping("/title")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<PagedResponse<TaskDTO>> getTaskByTitle(@RequestParam String title) {
        PagedResponse<TaskDTO> response = taskService.getTaskByTitle(title);
        return ResponseEntity.ok(
                PagedResponse.<TaskDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.OK.value())
                        .build()
        );
    }

    @PostMapping
    @PreAuthorize("hasAuthority('CREATE')")
    public ResponseEntity<PagedResponse<TaskDTO>> createTask(@RequestBody @Valid TaskDTO taskDTO) {
        PagedResponse<TaskDTO> response = taskService.createTask(taskDTO);
        return ResponseEntity.ok(
                PagedResponse.<TaskDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.CREATED.value())
                        .build()
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE')")
    public ResponseEntity<PagedResponse<TaskDTO>> updateTask
            (@PathVariable Long id,
             @RequestBody @Valid TaskDTO taskDTO) {
        PagedResponse<TaskDTO> response = taskService.updateTask(id, taskDTO);
        return ResponseEntity.ok(
                PagedResponse.<TaskDTO>builder()
                        .message(response.getMessage())
                        .content(response.getContent())
                        .code(HttpStatus.OK.value())
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        String delete = taskService.deleteTask(id);
        return ResponseEntity.ok(delete);
    }

    @PatchMapping("/complete/{id}")
    @PreAuthorize("hasAuthority('UPDATE')")
    public ResponseEntity<String> completeTask(@PathVariable Long id) {
        String response = taskService.completeTask(id);
        return ResponseEntity.ok(response);
    }


}

