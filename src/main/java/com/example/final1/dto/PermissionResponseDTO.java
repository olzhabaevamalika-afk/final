package com.example.final1.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PermissionResponseDTO {
    private Long id;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}