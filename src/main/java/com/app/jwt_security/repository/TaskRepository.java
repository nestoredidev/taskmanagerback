package com.app.jwt_security.repository;

import com.app.jwt_security.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    @Query("SELECT t FROM TaskEntity t WHERE t.title LIKE %?1%")
    List<TaskEntity> findTaskEntityByTitle(String title);

    @Query("SELECT t FROM TaskEntity t WHERE t.user.id = ?1")
    List<TaskEntity> filterTaskEntityByUserId(Long userId);

}
