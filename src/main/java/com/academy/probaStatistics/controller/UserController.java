package com.academy.probaStatistics.controller;

import com.academy.probaStatistics.entity.User;
import com.academy.probaStatistics.dto.UserDto;
import com.academy.probaStatistics.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    /**
     * Obtener todos los usuarios
     * @return ResponseEntity<List<UserDto>> lista de usuarios
     */
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserDto> userDtos = users.stream()
                .map(UserDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(userDtos);
    }

    /**
     * Obtener un usuario por su ID
     * @param id el ID del usuario
     * @return ResponseEntity<UserDto> el usuario encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(UserDto::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtener un usuario por su email
     * @param email el email del usuario
     * @return ResponseEntity<UserDto> el usuario encontrado
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email)
                .map(UserDto::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crear un nuevo usuario
     * @param userDto el usuario a crear
     * @return ResponseEntity<UserDto> el usuario creado
     */
    @PostMapping
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
        try {
            User user = userDto.toEntity();
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(new UserDto(createdUser));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Actualizar un usuario existente
     * @param id el ID del usuario a actualizar
     * @param userDetails los nuevos datos del usuario
     * @return ResponseEntity<User> el usuario actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        return userService.updateUser(id, userDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Eliminar un usuario por su ID
     * @param id el ID del usuario a eliminar
     * @return ResponseEntity<Void> respuesta de eliminación
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        if (userService.deleteUser(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Buscar usuarios por nombre
     * @param name el nombre o parte del nombre a buscar
     * @return ResponseEntity<List<User>> lista de usuarios que coinciden
     */
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsersByName(@RequestParam String name) {
        List<User> users = userService.searchUsersByName(name);
        return ResponseEntity.ok(users);
    }

    /**
     * Verificar si existe un usuario con el email especificado
     * @param email el email a verificar
     * @return ResponseEntity<Boolean> true si existe, false en caso contrario
     */
    @GetMapping("/exists/{email}")
    public ResponseEntity<Boolean> existsByEmail(@PathVariable String email) {
        boolean exists = userService.existsByEmail(email);
        return ResponseEntity.ok(exists);
    }

    /**
     * Asignar roles a un usuario
     * @param userId el ID del usuario
     * @param roleIds conjunto de IDs de roles
     * @return ResponseEntity<User> el usuario actualizado
     */
    @PostMapping("/{userId}/roles")
    public ResponseEntity<User> assignRolesToUser(@PathVariable Long userId, @RequestBody Set<Long> roleIds) {
        return userService.assignRolesToUser(userId, roleIds)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Agregar un rol a un usuario
     * @param userId el ID del usuario
     * @param roleId el ID del rol
     * @return ResponseEntity<User> el usuario actualizado
     */
    @PostMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<User> addRoleToUser(@PathVariable Long userId, @PathVariable Long roleId) {
        return userService.addRoleToUser(userId, roleId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Remover un rol de un usuario
     * @param userId el ID del usuario
     * @param roleId el ID del rol
     * @return ResponseEntity<User> el usuario actualizado
     */
    @DeleteMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<User> removeRoleFromUser(@PathVariable Long userId, @PathVariable Long roleId) {
        return userService.removeRoleFromUser(userId, roleId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtener usuarios por rol
     * @param roleName el nombre del rol
     * @return ResponseEntity<List<User>> lista de usuarios con ese rol
     */
    @GetMapping("/by-role/{roleName}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable String roleName) {
        List<User> users = userService.getUsersByRole(roleName);
        return ResponseEntity.ok(users);
    }

    /**
     * Verificar si un usuario tiene un rol específico
     * @param userId el ID del usuario
     * @param roleName el nombre del rol
     * @return ResponseEntity<Boolean> true si el usuario tiene el rol
     */
    @GetMapping("/{userId}/has-role/{roleName}")
    public ResponseEntity<Boolean> userHasRole(@PathVariable Long userId, @PathVariable String roleName) {
        boolean hasRole = userService.userHasRole(userId, roleName);
        return ResponseEntity.ok(hasRole);
    }
}
