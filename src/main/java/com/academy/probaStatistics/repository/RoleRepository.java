package com.academy.probaStatistics.repository;

import com.academy.probaStatistics.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
    /**
     * Buscar un rol por su nombre
     * @param name el nombre del rol
     * @return Optional<Role> el rol encontrado o empty si no existe
     */
    Optional<Role> findByName(String name);
    
    /**
     * Verificar si existe un rol con el nombre especificado
     * @param name el nombre a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByName(String name);
    
    /**
     * Buscar roles por nombre (búsqueda parcial, case-insensitive)
     * @param name el nombre o parte del nombre a buscar
     * @return List<Role> lista de roles que coinciden
     */
    List<Role> findByNameContainingIgnoreCase(String name);
    
    /**
     * Buscar roles por descripción (búsqueda parcial, case-insensitive)
     * @param description la descripción o parte de la descripción a buscar
     * @return List<Role> lista de roles que coinciden
     */
    List<Role> findByDescriptionContainingIgnoreCase(String description);
    
    /**
     * Obtener todos los roles ordenados por nombre
     * @return List<Role> lista de roles ordenados
     */
    List<Role> findAllByOrderByNameAsc();
    
    /**
     * Buscar roles por IDs
     * @param roleIds conjunto de IDs de roles
     * @return List<Role> lista de roles encontrados
     */
    List<Role> findByIdIn(Set<Long> roleIds);
}
