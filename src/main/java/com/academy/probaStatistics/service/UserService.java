package com.academy.probaStatistics.service;

import com.academy.probaStatistics.entity.User;
import com.academy.probaStatistics.entity.Role;
import com.academy.probaStatistics.repository.UserRepository;
import com.academy.probaStatistics.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RoleService roleService;

    /**
     * Obtener todos los usuarios
     * @return List<User> lista de todos los usuarios
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Obtener un usuario por su ID
     * @param id el ID del usuario
     * @return Optional<User> el usuario encontrado o empty si no existe
     */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /**
     * Obtener un usuario por su email
     * @param email el email del usuario
     * @return Optional<User> el usuario encontrado o empty si no existe
     */
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Crear un nuevo usuario
     * @param user el usuario a crear
     * @return User el usuario creado
     */
    public User createUser(User user) {
        // Verificar si el email ya existe
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Ya existe un usuario con el email: " + user.getEmail());
        }
        return userRepository.save(user);
    }

    /**
     * Actualizar un usuario existente
     * @param id el ID del usuario a actualizar
     * @param userDetails los nuevos datos del usuario
     * @return Optional<User> el usuario actualizado o empty si no existe
     */
    public Optional<User> updateUser(Long id, User userDetails) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    existingUser.setName(userDetails.getName());
                    existingUser.setEmail(userDetails.getEmail());
                    existingUser.setPassword(userDetails.getPassword());
                    return userRepository.save(existingUser);
                });
    }

    /**
     * Eliminar un usuario por su ID
     * @param id el ID del usuario a eliminar
     * @return true si se eliminó correctamente, false si no existe
     */
    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Buscar usuarios por nombre
     * @param name el nombre o parte del nombre a buscar
     * @return List<User> lista de usuarios que coinciden
     */
    public List<User> searchUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Verificar si existe un usuario con el email especificado
     * @param email el email a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    /**
     * Asignar roles a un usuario
     * @param userId el ID del usuario
     * @param roleIds conjunto de IDs de roles
     * @return Optional<User> el usuario actualizado o empty si no existe
     */
    public Optional<User> assignRolesToUser(Long userId, Set<Long> roleIds) {
        return userRepository.findById(userId)
                .map(user -> {
                    List<Role> roles = roleService.getRolesByIds(roleIds);
                    user.getRoles().clear();
                    roles.forEach(user::addRole);
                    return userRepository.save(user);
                });
    }

    /**
     * Agregar un rol a un usuario
     * @param userId el ID del usuario
     * @param roleId el ID del rol
     * @return Optional<User> el usuario actualizado o empty si no existe
     */
    public Optional<User> addRoleToUser(Long userId, Long roleId) {
        return userRepository.findById(userId)
                .flatMap(user -> roleService.getRoleById(roleId)
                        .map(role -> {
                            user.addRole(role);
                            return userRepository.save(user);
                        }));
    }

    /**
     * Remover un rol de un usuario
     * @param userId el ID del usuario
     * @param roleId el ID del rol
     * @return Optional<User> el usuario actualizado o empty si no existe
     */
    public Optional<User> removeRoleFromUser(Long userId, Long roleId) {
        return userRepository.findById(userId)
                .flatMap(user -> roleService.getRoleById(roleId)
                        .map(role -> {
                            user.removeRole(role);
                            return userRepository.save(user);
                        }));
    }

    /**
     * Obtener usuarios por rol
     * @param roleName el nombre del rol
     * @return List<User> lista de usuarios con ese rol
     */
    public List<User> getUsersByRole(String roleName) {
        return roleService.getRoleByName(roleName)
                .map(role -> userRepository.findByRolesContaining(role))
                .orElse(List.of());
    }

    /**
     * Verificar si un usuario tiene un rol específico
     * @param userId el ID del usuario
     * @param roleName el nombre del rol
     * @return true si el usuario tiene el rol, false en caso contrario
     */
    public boolean userHasRole(Long userId, String roleName) {
        return userRepository.findById(userId)
                .map(user -> user.getRoles().stream()
                        .anyMatch(role -> role.getName().equals(roleName)))
                .orElse(false);
    }
}
