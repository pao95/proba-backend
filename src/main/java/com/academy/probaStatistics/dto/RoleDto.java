package com.academy.probaStatistics.dto;

import com.academy.probaStatistics.entity.Role;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleDto {
    
    private Long id;
    private String name;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Constructor para convertir de Entity a DTO
    public RoleDto(Role role) {
        this.id = role.getId();
        this.name = role.getName();
        this.description = role.getDescription();
        this.createdAt = role.getCreatedAt();
        this.updatedAt = role.getUpdatedAt();
    }
    
    // Método para convertir de DTO a Entity
    public Role toEntity() {
        Role role = new Role();
        role.setId(this.id);
        role.setName(this.name);
        role.setDescription(this.description);
        role.setCreatedAt(this.createdAt);
        role.setUpdatedAt(this.updatedAt);
        return role;
    }
}
