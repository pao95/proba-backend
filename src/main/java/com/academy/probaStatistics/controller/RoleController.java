package com.academy.probaStatistics.controller;

import com.academy.probaStatistics.entity.Role;
import com.academy.probaStatistics.dto.RoleDto;
import com.academy.probaStatistics.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RoleController {

    private final RoleService roleService;

    /**
     * Obtener todos los roles
     * @return ResponseEntity<List<RoleDto>> lista de roles
     */
    @GetMapping
    public ResponseEntity<List<RoleDto>> getAllRoles() {
        List<Role> roles = roleService.getAllRoles();
        List<RoleDto> roleDtos = roles.stream()
                .map(RoleDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(roleDtos);
    }

    /**
     * Obtener un rol por su ID
     * @param id el ID del rol
     * @return ResponseEntity<Role> el rol encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
        return roleService.getRoleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtener un rol por su nombre
     * @param name el nombre del rol
     * @return ResponseEntity<Role> el rol encontrado
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<Role> getRoleByName(@PathVariable String name) {
        return roleService.getRoleByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crear un nuevo rol
     * @param role el rol a crear
     * @return ResponseEntity<Role> el rol creado
     */
    @PostMapping
    public ResponseEntity<Role> createRole(@Valid @RequestBody Role role) {
        try {
            Role createdRole = roleService.createRole(role);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRole);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Actualizar un rol existente
     * @param id el ID del rol a actualizar
     * @param roleDetails los nuevos datos del rol
     * @return ResponseEntity<Role> el rol actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable Long id, @Valid @RequestBody Role roleDetails) {
        try {
            return roleService.updateRole(id, roleDetails)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Eliminar un rol por su ID
     * @param id el ID del rol a eliminar
     * @return ResponseEntity<Void> respuesta de eliminación
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        if (roleService.deleteRole(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Buscar roles por nombre
     * @param name el nombre o parte del nombre a buscar
     * @return ResponseEntity<List<Role>> lista de roles que coinciden
     */
    @GetMapping("/search/name")
    public ResponseEntity<List<Role>> searchRolesByName(@RequestParam String name) {
        List<Role> roles = roleService.searchRolesByName(name);
        return ResponseEntity.ok(roles);
    }

    /**
     * Buscar roles por descripción
     * @param description la descripción o parte de la descripción a buscar
     * @return ResponseEntity<List<Role>> lista de roles que coinciden
     */
    @GetMapping("/search/description")
    public ResponseEntity<List<Role>> searchRolesByDescription(@RequestParam String description) {
        List<Role> roles = roleService.searchRolesByDescription(description);
        return ResponseEntity.ok(roles);
    }

    /**
     * Verificar si existe un rol con el nombre especificado
     * @param name el nombre a verificar
     * @return ResponseEntity<Boolean> true si existe, false en caso contrario
     */
    @GetMapping("/exists/{name}")
    public ResponseEntity<Boolean> existsByName(@PathVariable String name) {
        boolean exists = roleService.existsByName(name);
        return ResponseEntity.ok(exists);
    }

    /**
     * Crear roles por defecto
     * @return ResponseEntity<String> mensaje de confirmación
     */
    @PostMapping("/init")
    public ResponseEntity<String> initializeDefaultRoles() {
        roleService.createDefaultRoles();
        return ResponseEntity.ok("Roles por defecto creados exitosamente");
    }
}
