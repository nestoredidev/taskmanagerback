package com.app.jwt_security;

import com.app.jwt_security.entity.PermissionEntity;
import com.app.jwt_security.entity.RoleEntity;
import com.app.jwt_security.entity.UserEntity;
import com.app.jwt_security.enums.RoleEnum;
import com.app.jwt_security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Set;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

   /* @Bean
    CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            // Crear permisos iniciales
            PermissionEntity create = PermissionEntity.builder().name("CREATE").build();
            PermissionEntity read = PermissionEntity.builder().name("READ").build();
            PermissionEntity update = PermissionEntity.builder().name("UPDATE").build();
            PermissionEntity delete = PermissionEntity.builder().name("DELETE").build();
            PermissionEntity refactor = PermissionEntity.builder().name("REFACTOR").build();

            // Crear los roles
            RoleEntity admin = RoleEntity.builder().roleEnum(RoleEnum.ADMIN).permissions(Set.of(create, read, update, delete)).build();
            RoleEntity user = RoleEntity.builder().roleEnum(RoleEnum.USER).permissions(Set.of(create, read)).build();
            RoleEntity invited = RoleEntity.builder().roleEnum(RoleEnum.INVITED).permissions(Set.of(read)).build();

            //crear usuarios
            UserEntity userSantiago = UserEntity.builder()
                    .username("santiago")
                    .password("1234")
                    .isEnabled(true)
                    .acountNoExpired(true)
                    .accountNoLocked(true)
                    .credentialsNoExpired(true)
                    .roles(Set.of(admin))
                    .build();


            // Guardar los usuarios en la base de datos
            userRepository.save(userSantiago);
        };
    }*/
}
