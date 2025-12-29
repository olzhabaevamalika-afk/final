package com.example.final1.services.impl;

import com.example.final1.dto.PermissionRequestDTO;
import com.example.final1.dto.PermissionResponseDTO;
import com.example.final1.mappers.PermissionMapper;
import com.example.final1.models.Permission;
import com.example.final1.repositories.PermissionRepository;
import com.example.final1.services.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    @Override
    public PermissionResponseDTO createPermission(PermissionRequestDTO request) {
        Permission permission = permissionMapper.toEntity(request);
        Permission saved = permissionRepository.save(permission);
        return permissionMapper.toDto(saved);
    }

    @Override
    public PermissionResponseDTO getPermissionById(Long id) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Permission not found"));
        return permissionMapper.toDto(permission);
    }

    @Override
    public List<PermissionResponseDTO> getAllPermissions() {
        return permissionRepository.findAll().stream()
                .map(permissionMapper::toDto)
                .toList();
    }

    @Override
    public void deletePermission(Long id) {
        permissionRepository.deleteById(id);
    }
}

//
//package com.example.final1.services.impl;
//
//import com.example.final1.dto.PermissionRequestDTO;
//import com.example.final1.dto.PermissionResponseDTO;
//import com.example.final1.mapper.PermissionMapper;
//import com.example.final1.models.Permission;
//import com.example.final1.repositories.PermissionRepository;
//import com.example.final1.services.PermissionService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class PermissionServiceImpl implements PermissionService {
//
//    private final PermissionRepository permissionRepository;
//    private final PermissionMapper permissionMapper;
//
//    @Override
//    @Transactional
//    public PermissionResponseDTO createPermission(PermissionRequestDTO request) {
//        if (permissionRepository.findByRole(request.getRole()).isPresent()) {
//            throw new RuntimeException("Permission with this role already exists");
//        }
//
//        Permission permission = permissionMapper.toEntity(request);
//        Permission saved = permissionRepository.save(permission);
//        return permissionMapper.toDto(saved);
//    }
//
//    @Override
//    public PermissionResponseDTO getPermissionById(Long id) {
//        Permission permission = permissionRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Permission not found"));
//        return permissionMapper.toDto(permission);
//    }
//
//    @Override
//    public List<PermissionResponseDTO> getAllPermissions() {
//        return permissionRepository.findAll().stream()
//                .map(permissionMapper::toDto)
//                .toList();
//    }
//
//    @Override
//    @Transactional
//    public void deletePermission(Long id) {
//        if (!permissionRepository.existsById(id)) {
//            throw new RuntimeException("Permission not found");
//        }
//        permissionRepository.deleteById(id);
//    }
//}