package com.example.final1.services;

import com.example.final1.dto.PermissionRequestDTO;
import com.example.final1.dto.PermissionResponseDTO;
import java.util.List;

public interface PermissionService {
    PermissionResponseDTO createPermission(PermissionRequestDTO request);
    PermissionResponseDTO getPermissionById(Long id);
    List<PermissionResponseDTO> getAllPermissions();
    void deletePermission(Long id);
}


