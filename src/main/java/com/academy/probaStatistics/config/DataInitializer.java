package com.academy.probaStatistics.config;

import com.academy.probaStatistics.entity.Role;
import com.academy.probaStatistics.entity.User;
import com.academy.probaStatistics.service.RoleService;
import com.academy.probaStatistics.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final RoleService roleService;
    private final UserService userService;

    @Override
    public void run(String... args) throws Exception {
        log.info("Inicializando datos por defecto...");
        
        try {
            // Crear roles por defecto
            roleService.createDefaultRoles();
            log.info("Roles por defecto creados exitosamente");
            
            // Crear usuarios de prueba
            createTestUsers();
            log.info("Usuarios de prueba creados exitosamente");
            
        } catch (Exception e) {
            log.error("Error al crear datos por defecto: {}", e.getMessage());
        }
        
        log.info("Inicialización de datos completada");
    }

    /**
     * Crear usuarios de prueba con diferentes roles
     */
    private void createTestUsers() {
        // Verificar si ya existen usuarios de prueba
        if (userService.getAllUsers().isEmpty()) {
            log.info("Creando usuarios de prueba...");
            
            // Obtener roles existentes
            Role adminRole = roleService.getRoleByName("ADMIN").orElse(null);
            Role userRole = roleService.getRoleByName("USER").orElse(null);
            Role moderatorRole = roleService.getRoleByName("MODERATOR").orElse(null);
            
            // Usuario Administrador
            User adminUser = new User();
            adminUser.setName("Administrador Principal");
            adminUser.setEmail("admin@probastatistics.com");
            adminUser.setPassword("admin123");
            adminUser = userService.createUser(adminUser);
            
            if (adminRole != null) {
                userService.addRoleToUser(adminUser.getId(), adminRole.getId());
                log.info("Usuario administrador creado: {}", adminUser.getEmail());
            }
            
            // Usuario Moderador
            User moderatorUser = new User();
            moderatorUser.setName("Moderador del Sistema");
            moderatorUser.setEmail("moderator@probastatistics.com");
            moderatorUser.setPassword("moderator123");
            moderatorUser = userService.createUser(moderatorUser);
            
            if (moderatorRole != null) {
                userService.addRoleToUser(moderatorUser.getId(), moderatorRole.getId());
                log.info("Usuario moderador creado: {}", moderatorUser.getEmail());
            }
            
            // Usuario Estándar
            User standardUser = new User();
            standardUser.setName("Usuario Estándar");
            standardUser.setEmail("user@probastatistics.com");
            standardUser.setPassword("user123");
            standardUser = userService.createUser(standardUser);
            
            if (userRole != null) {
                userService.addRoleToUser(standardUser.getId(), userRole.getId());
                log.info("Usuario estándar creado: {}", standardUser.getEmail());
            }
            
            // Usuario con múltiples roles
            User multiRoleUser = new User();
            multiRoleUser.setName("Usuario Multi-Rol");
            multiRoleUser.setEmail("multiuser@probastatistics.com");
            multiRoleUser.setPassword("multi123");
            multiRoleUser = userService.createUser(multiRoleUser);
            
            Set<Long> roleIds = new HashSet<>();
            if (userRole != null) roleIds.add(userRole.getId());
            if (moderatorRole != null) roleIds.add(moderatorRole.getId());
            
            if (!roleIds.isEmpty()) {
                userService.assignRolesToUser(multiRoleUser.getId(), roleIds);
                log.info("Usuario multi-rol creado: {}", multiRoleUser.getEmail());
            }
            
            // Usuarios adicionales para pruebas
            createAdditionalTestUsers();
            
        } else {
            log.info("Ya existen usuarios en la base de datos, saltando creación de usuarios de prueba");
        }
    }

    /**
     * Crear usuarios adicionales para pruebas
     */
    private void createAdditionalTestUsers() {
        Role userRole = roleService.getRoleByName("USER").orElse(null);
        
        // Usuarios adicionales
        String[][] testUsers = {
            {"Ana García", "ana.garcia@example.com", "ana123"},
            {"Carlos López", "carlos.lopez@example.com", "carlos123"},
            {"María Rodríguez", "maria.rodriguez@example.com", "maria123"},
            {"Pedro Martínez", "pedro.martinez@example.com", "pedro123"},
            {"Laura Sánchez", "laura.sanchez@example.com", "laura123"},
            {"Roberto Torres", "roberto.torres@example.com", "roberto123"},
            {"Carmen Vega", "carmen.vega@example.com", "carmen123"},
            {"Diego Morales", "diego.morales@example.com", "diego123"},
            {"Sofia Herrera", "sofia.herrera@example.com", "sofia123"},
            {"Javier Ruiz", "javier.ruiz@example.com", "javier123"}
        };
        
        for (String[] userData : testUsers) {
            try {
                User user = new User();
                user.setName(userData[0]);
                user.setEmail(userData[1]);
                user.setPassword(userData[2]);
                user = userService.createUser(user);
                
                if (userRole != null) {
                    userService.addRoleToUser(user.getId(), userRole.getId());
                }
                
                log.info("Usuario de prueba creado: {}", user.getEmail());
            } catch (Exception e) {
                log.warn("No se pudo crear el usuario {}: {}", userData[1], e.getMessage());
            }
        }
    }
}
