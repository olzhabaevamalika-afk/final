package com.example.final1.mappers;

import com.example.final1.dto.PermissionRequestDTO;
import com.example.final1.dto.PermissionResponseDTO;
import com.example.final1.models.Permission;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Permission toEntity(PermissionRequestDTO dto);

    PermissionResponseDTO toDto(Permission permission);
}