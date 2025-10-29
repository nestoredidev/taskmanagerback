package com.app.jwt_security.repository;

import com.app.jwt_security.DTO.PermissionDTO;
import com.app.jwt_security.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PermissionRepository extends JpaRepository<PermissionEntity, Long> {

    PermissionEntity findPermissionEntityByName(String name);

    boolean existsByName(String name);

    List<PermissionEntity> findPermissionEntitiesByNameIn(List<String> names);
}
