package com.app.jwt_security.repository;

import com.app.jwt_security.DTO.UserDto;
import com.app.jwt_security.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    @Query("SELECT u FROM UserEntity u WHERE u.username = ?1")
    Optional<UserEntity> findByUserEntityByUsername(String username);

    @Query("SELECT u FROM UserEntity u WHERE u.username = ?1")
    Optional<UserEntity> findUser(String username);

    /*  @Query("SELECT t FROM TaskEntity t WHERE t.title LIKE %?1%")*/
    @Query("SELECT t FROM UserEntity t WHERE t.username LIKE %?1%")
    List<UserEntity> findByUserEntityByUsernameContaining(String username);
}
