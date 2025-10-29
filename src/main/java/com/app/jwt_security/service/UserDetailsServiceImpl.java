package com.app.jwt_security.service;

import com.app.jwt_security.DTO.*;
import com.app.jwt_security.entity.RoleEntity;
import com.app.jwt_security.entity.UserEntity;
import com.app.jwt_security.exception.BadRequestException;
import com.app.jwt_security.exception.ResourceNotFoundException;
import com.app.jwt_security.mapper.UserMapper;
import com.app.jwt_security.repository.RoleRepository;
import com.app.jwt_security.repository.UserRepository;
import com.app.jwt_security.utils.JwtUtils;
import com.app.jwt_security.utils.pagination.PagedResponse;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final JwtUtils jwtUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findByUserEntityByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found" + username));

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        userEntity.getRoles().forEach(role -> {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleEnum().name()));
        });
        userEntity.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .forEach(permission -> {
                    authorities.add(new SimpleGrantedAuthority(permission.getName()));
                });



        return new User(
                userEntity.getUsername(),
                userEntity.getPassword(),
                userEntity.getIsEnabled(),
                userEntity.getAcountNoExpired(),
                userEntity.getCredentialsNoExpired(),
                userEntity.getAccountNoLocked(),
                authorities
        );
    }

    public Authentication authenticate(String username, String password) {
        UserDetails userDetails = loadUserByUsername(username);

        if (userDetails == null) {
            throw new BadRequestException("Invalid username or password");
        }
        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadRequestException("Invalid password or username");
        }

        return new UsernamePasswordAuthenticationToken(username, userDetails.getPassword(), userDetails.getAuthorities());
    }

    public AuthResponse loginUser(AuthLoginRequest authLoginRequest) {
        String username = authLoginRequest.username();
        String password = authLoginRequest.password();
        Authentication authentication = this.authenticate(username, password);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String accessToken = jwtUtils.CreateToken(authentication);
        String userId = userRepository.findByUserEntityByUsername(username)
                .orElseThrow(() -> new BadRequestException("User not found"))
                .getId().toString();
        String roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith("ROLE_"))
                .collect(Collectors.joining(","));
        AuthResponse authResponse = new AuthResponse(
                userId,
                roles.toString(),
                username,
                "User logged in successfully",
                accessToken,
                true
        );
        return authResponse;
    }

    public AuthResponse createUser(AuthCreateUserRequest authCreateUserRequest) {
        String username = authCreateUserRequest.username();
        String password = passwordEncoder.encode(authCreateUserRequest.password());
        List<String> roles = authCreateUserRequest.roleRequest().roleListName();

        Set<RoleEntity> roleEntitySet = roleRepository.findRoleEntitiesByRoleEnumIn(roles)
                .stream().collect(Collectors.toSet());

        if (roleEntitySet.isEmpty()) {
            throw new BadRequestException("Invalid roles");
        }
        UserEntity userEntity = UserEntity.builder()
                .username(username)
                .password(password)
                .isEnabled(true)
                .acountNoExpired(true)
                .credentialsNoExpired(true)
                .accountNoLocked(true)
                .roles(roleEntitySet)
                .build();

        UserEntity userCreated = userRepository.save(userEntity);
        List<SimpleGrantedAuthority> authoritiesList = new ArrayList<>();
        userCreated.getRoles().forEach(role -> {
            authoritiesList.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleEnum().name()));
        });
        userCreated.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
                .forEach(permission -> {
                    authoritiesList.add(new SimpleGrantedAuthority(permission.getName()));
                });
        Authentication authentication = new UsernamePasswordAuthenticationToken(userCreated.getUsername(), userCreated.getPassword(), authoritiesList);
        String accessToken = jwtUtils.CreateToken(authentication);
        AuthResponse authResponse = new AuthResponse(
                userCreated.getId().toString(),
                userCreated.getRoles().toString(),
                userCreated.getUsername(),
                "User created successfully",
                accessToken,
                true
        );
        return authResponse;
    }

    public AuthResponse verifyToken(String token) {
        try {
            // 1. Validar firma / expiración
            DecodedJWT decodedJWT = jwtUtils.validateToken(token);

            // 2. Extraer username del token
            String username = jwtUtils.extractUsername(decodedJWT);
            UserEntity user = userRepository.findByUserEntityByUsername(username)
                    .orElseThrow(() -> new BadRequestException("Usuario no existe"));

            if (!user.getIsEnabled() || !user.getAcountNoExpired()
                    || !user.getCredentialsNoExpired() || !user.getAccountNoLocked()) {
                throw new BadRequestException("Cuenta no válida");
            }

            // 3. Obtener solo roles (sin permisos)
            String roles = user.getRoles().stream()
                    .map(r -> "ROLE_" + r.getRoleEnum().name())
                    .collect(Collectors.joining(","));

            return new AuthResponse(
                    user.getId().toString(),
                    roles,
                    username,
                    "Token válido",
                    null,      // No se genera nuevo token aquí (opcional emitir uno nuevo)
                    true
            );
        } catch (BadCredentialsException ex) {
            throw new BadRequestException("Token inválido: " + ex.getMessage());
        } catch (Exception ex) {
            throw new BadRequestException("Error al validar token: " + ex.getMessage());
        }
    }

    public AuthResponse logoutUser() {
        SecurityContextHolder.clearContext();
        return new AuthResponse(
                "",
                null,
                null,
                "User logged out successfully",
                null,
                true
        );
    }

    public PagedResponse<UserDto> getUserByName(String username) {
        List<UserEntity> users = userRepository.findByUserEntityByUsernameContaining(username);
        if (users.isEmpty()) {
            return PagedResponse.empty(
                    new PageImpl<>(users), 204, "No hay usuarios con el nombre: " + username
            );
        }
        List<UserDto> userDTOList = users.stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());

        Page<UserDto> userDTOPage = new PageImpl<>(userDTOList);
        return PagedResponse.fromPage(
                userDTOPage,
                200,
                "Lista de usuarios con el nombre: " + username
        );
    }
}
