package com.academy.probaStatistics.repository;

import com.academy.probaStatistics.entity.User;
import com.academy.probaStatistics.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Buscar un usuario por su email
     * @param email el email del usuario
     * @return Optional<User> el usuario encontrado o empty si no existe
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Verificar si existe un usuario con el email especificado
     * @param email el email a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByEmail(String email);
    
    /**
     * Buscar usuarios por nombre (búsqueda parcial, case-insensitive)
     * @param name el nombre o parte del nombre a buscar
     * @return List<User> lista de usuarios que coinciden
     */
    List<User> findByNameContainingIgnoreCase(String name);
    
    /**
     * Buscar usuarios que tengan un rol específico
     * @param role el rol a buscar
     * @return List<User> lista de usuarios que tienen ese rol
     */
    List<User> findByRolesContaining(Role role);
}
