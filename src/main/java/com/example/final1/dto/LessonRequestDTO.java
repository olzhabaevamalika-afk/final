package com.example.final1.dto;

import lombok.Data;

@Data
public class LessonRequestDTO {
    private String title;
    private String content;
    private Long courseId;
}