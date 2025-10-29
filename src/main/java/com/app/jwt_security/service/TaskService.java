package com.app.jwt_security.service;

import com.app.jwt_security.DTO.TaskDTO;
import com.app.jwt_security.utils.pagination.PagedResponse;
import org.springframework.data.domain.Pageable;

public interface TaskService {

    PagedResponse<TaskDTO> getAllTasks(Pageable pageable);

    PagedResponse<TaskDTO> getTasksByUserId(Long userId, Pageable pageable);

    PagedResponse<TaskDTO> getTaskById(Long id);

    PagedResponse<TaskDTO> getTaskByTitle(String title);

    PagedResponse<TaskDTO> createTask(TaskDTO taskDTO);

    PagedResponse<TaskDTO> updateTask(Long id, TaskDTO taskDTO);

    String deleteTask(Long id);

    String completeTask(Long id);

}
