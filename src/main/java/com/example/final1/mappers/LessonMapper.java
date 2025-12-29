package com.example.final1.mappers;

import com.example.final1.dto.LessonRequestDTO;
import com.example.final1.dto.LessonResponseDTO;
import com.example.final1.models.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LessonMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "course", ignore = true)
    @Mapping(target = "assignments", ignore = true)
    Lesson toEntity(LessonRequestDTO dto);

    @Mapping(target = "courseId", source = "course.id")
    @Mapping(target = "courseTitle", source = "course.title")
    LessonResponseDTO toDto(Lesson lesson);
}