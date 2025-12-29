package com.example.final1.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AssignmentResponseDTO {
    private Long id;
    private String title;
    private String description;
    private Integer maxScore;
    private LocalDateTime dueDate;
    private Long lessonId;
    private String lessonTitle;
    private LocalDateTime createdAt;
}