package com.academy.probaStatistics.service;

import com.academy.probaStatistics.entity.Role;
import com.academy.probaStatistics.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;

    /**
     * Obtener todos los roles ordenados por nombre
     * @return List<Role> lista de todos los roles
     */
    public List<Role> getAllRoles() {
        return roleRepository.findAllByOrderByNameAsc();
    }

    /**
     * Obtener un rol por su ID
     * @param id el ID del rol
     * @return Optional<Role> el rol encontrado o empty si no existe
     */
    public Optional<Role> getRoleById(Long id) {
        return roleRepository.findById(id);
    }

    /**
     * Obtener un rol por su nombre
     * @param name el nombre del rol
     * @return Optional<Role> el rol encontrado o empty si no existe
     */
    public Optional<Role> getRoleByName(String name) {
        return roleRepository.findByName(name);
    }

    /**
     * Crear un nuevo rol
     * @param role el rol a crear
     * @return Role el rol creado
     */
    public Role createRole(Role role) {
        // Verificar si el nombre ya existe
        if (roleRepository.existsByName(role.getName())) {
            throw new RuntimeException("Ya existe un rol con el nombre: " + role.getName());
        }
        return roleRepository.save(role);
    }

    /**
     * Actualizar un rol existente
     * @param id el ID del rol a actualizar
     * @param roleDetails los nuevos datos del rol
     * @return Optional<Role> el rol actualizado o empty si no existe
     */
    public Optional<Role> updateRole(Long id, Role roleDetails) {
        return roleRepository.findById(id)
                .map(existingRole -> {
                    // Verificar si el nuevo nombre ya existe en otro rol
                    if (!existingRole.getName().equals(roleDetails.getName()) && 
                        roleRepository.existsByName(roleDetails.getName())) {
                        throw new RuntimeException("Ya existe un rol con el nombre: " + roleDetails.getName());
                    }
                    
                    existingRole.setName(roleDetails.getName());
                    existingRole.setDescription(roleDetails.getDescription());
                    return roleRepository.save(existingRole);
                });
    }

    /**
     * Eliminar un rol por su ID
     * @param id el ID del rol a eliminar
     * @return true si se eliminó correctamente, false si no existe
     */
    public boolean deleteRole(Long id) {
        if (roleRepository.existsById(id)) {
            roleRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Buscar roles por nombre
     * @param name el nombre o parte del nombre a buscar
     * @return List<Role> lista de roles que coinciden
     */
    public List<Role> searchRolesByName(String name) {
        return roleRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Buscar roles por descripción
     * @param description la descripción o parte de la descripción a buscar
     * @return List<Role> lista de roles que coinciden
     */
    public List<Role> searchRolesByDescription(String description) {
        return roleRepository.findByDescriptionContainingIgnoreCase(description);
    }

    /**
     * Verificar si existe un rol con el nombre especificado
     * @param name el nombre a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existsByName(String name) {
        return roleRepository.existsByName(name);
    }

    /**
     * Obtener roles por IDs
     * @param roleIds conjunto de IDs de roles
     * @return List<Role> lista de roles encontrados
     */
    public List<Role> getRolesByIds(Set<Long> roleIds) {
        return roleRepository.findByIdIn(roleIds);
    }

    /**
     * Crear roles por defecto si no existen
     */
    public void createDefaultRoles() {
        createRoleIfNotExists("ADMIN", "Administrador del sistema");
        createRoleIfNotExists("USER", "Usuario estándar");
        createRoleIfNotExists("MODERATOR", "Moderador del sistema");
    }

    /**
     * Crear un rol si no existe
     * @param name nombre del rol
     * @param description descripción del rol
     */
    private void createRoleIfNotExists(String name, String description) {
        if (!roleRepository.existsByName(name)) {
            Role role = new Role();
            role.setName(name);
            role.setDescription(description);
            roleRepository.save(role);
        }
    }
}
