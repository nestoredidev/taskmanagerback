package com.app.jwt_security.service.Implements;

import com.app.jwt_security.DTO.TaskDTO;
import com.app.jwt_security.entity.TaskEntity;
import com.app.jwt_security.entity.UserEntity;
import com.app.jwt_security.exception.ResourceNotFoundException;
import com.app.jwt_security.mapper.TaskMapper;
import com.app.jwt_security.repository.TaskRepository;
import com.app.jwt_security.repository.UserRepository;
import com.app.jwt_security.service.TaskService;
import com.app.jwt_security.utils.pagination.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImplements implements TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    public PagedResponse<TaskDTO> getAllTasks(Pageable pageable) {
        Page<TaskEntity> tasks = taskRepository.findAll(pageable);
        if (tasks.getNumberOfElements() == 0) {
            return PagedResponse.empty(
                    tasks, 204, "No hay tareas disponibles"
            );
        }
        Page<TaskDTO> taskDTOPage = tasks.map(TaskMapper::toDTO);
        return PagedResponse.fromPage(
                taskDTOPage,
                200,
                "Lista de tareas"
        );
    }

    @Override
    public PagedResponse<TaskDTO> getTasksByUserId(Long userId, Pageable pageable) {

        UserEntity userVerified = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + userId));

        List<TaskEntity> tasks = taskRepository.filterTaskEntityByUserId(userVerified.getId())
                .stream().toList();

        if (tasks.isEmpty()) {
            Page<TaskDTO> emptyPage = new PageImpl<>(List.of(), pageable, 0);
            return PagedResponse.fromPage(
                    emptyPage, 204, "No hay tareas disponibles para el usuario con id: " + userId
            );
        }

        Page<TaskDTO> taskDTOPage = tasks.stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.collectingAndThen(Collectors.toList(),
                        list -> new PageImpl<>(list, pageable, list.size())));

        return PagedResponse.fromPage(
                taskDTOPage,
                200,
                "Lista de tareas del usuario con id: " + userId
        );
    }

    @Override
    public PagedResponse<TaskDTO> getTaskById(Long id) {
        TaskDTO taskById = taskRepository.findById(id)
                .map(TaskMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        return PagedResponse.single(
                taskById,
                200,
                "Tarea encontrada con ID: " + id
        );
    }

    @Override
    public PagedResponse<TaskDTO> getTaskByTitle(String title) {
        List<TaskEntity> taskByTitle = taskRepository.findTaskEntityByTitle(title);
        if (taskByTitle == null) {
            throw new ResourceNotFoundException("Tarea no encontrada con titulo: " + title);
        }
        List<TaskDTO> taskDTOList = taskByTitle.stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
        Page<TaskDTO> taskDTOPage = new PageImpl<>(taskDTOList);
        return PagedResponse.fromPage(
                taskDTOPage,
                200,
                "Tarea encontrada con titulo: " + title
        );
    }

    @Override
    public PagedResponse<TaskDTO> createTask(TaskDTO taskDTO) {
        UserEntity userVerified = userRepository.findById(taskDTO.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + taskDTO.getUserId()));

        TaskEntity newTask = TaskEntity.builder()
                .title(taskDTO.getTitle())
                .description(taskDTO.getDescription())
                .completed(taskDTO.isCompleted())
                .user(userVerified)
                .build();
        TaskEntity savedTask = taskRepository.save(newTask);
        TaskDTO taskDTOs = TaskMapper.toDTO(savedTask);
        return PagedResponse.single(
                taskDTOs,
                201,
                "Tarea creada exitosamente"
        );
    }

    @Override
    public PagedResponse<TaskDTO> updateTask(Long id, TaskDTO taskDTO) {
        TaskEntity existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));

        existingTask.setTitle(taskDTO.getTitle());
        existingTask.setDescription(taskDTO.getDescription());
        existingTask.setCompleted(taskDTO.isCompleted());

        TaskEntity updatedTask = taskRepository.save(existingTask);
        TaskDTO updatedTaskDTO = TaskMapper.toDTO(updatedTask);

        return PagedResponse.single(
                updatedTaskDTO,
                200,
                "Tarea actualizada exitosamente"
        );
    }

    @Override
    public String deleteTask(Long id) {
        TaskEntity existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        taskRepository.delete(existingTask);
        return "Tarea eliminada exitosamente";
    }

    @Override
    public String completeTask(Long id) {
        TaskEntity existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        existingTask.setCompleted(true);
        taskRepository.save(existingTask);
        return "Tarea marcada como completada exitosamente";
    }
}
