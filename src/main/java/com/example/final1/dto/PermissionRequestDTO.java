package com.example.final1.dto;

import lombok.Data;

@Data
public class PermissionRequestDTO {
    private String role;
    private String description; // опционально
}