package com.example.final1.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LessonResponseDTO {
    private Long id;
    private String title;
    private String content;
    private Long courseId;
    private String courseTitle;
    private LocalDateTime createdAt;
}