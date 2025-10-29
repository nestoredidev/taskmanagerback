package com.app.jwt_security.mapper;

import com.app.jwt_security.DTO.TaskDTO;
import com.app.jwt_security.entity.TaskEntity;

public class TaskMapper {

    public static TaskDTO toDTO(TaskEntity taskEntity) {
        if (taskEntity == null) return null;
        return TaskDTO.builder()
                .id(taskEntity.getId())
                .title(taskEntity.getTitle())
                .description(taskEntity.getDescription())
                .completed(taskEntity.getCompleted())
                .userId(taskEntity.getUser().getId())
                .username(taskEntity.getUser().getUsername())
                .build();
    }

    public static TaskEntity toEntity(TaskDTO taskDTO) {
        if (taskDTO == null) return null;
        return TaskEntity.builder()
                .id(taskDTO.getId())
                .title(taskDTO.getTitle())
                .description(taskDTO.getDescription())
                .completed(taskDTO.isCompleted())
                .user(taskDTO.getUser())
                .build();
    }
}
