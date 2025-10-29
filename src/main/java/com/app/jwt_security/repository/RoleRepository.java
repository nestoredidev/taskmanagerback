package com.app.jwt_security.repository;

import com.app.jwt_security.entity.RoleEntity;
import com.app.jwt_security.enums.RoleEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Long> {

    List<RoleEntity> findRoleEntitiesByRoleEnumIn(List<String> roleEnumList);

    List<RoleEntity> findRoleEntitiesByRoleEnum(RoleEnum roleEnum);

    boolean existsByRoleEnum(RoleEnum roleEnum);
}
