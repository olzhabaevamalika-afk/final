package com.example.final1.mappers;

import com.example.final1.dto.AssignmentRequestDTO;
import com.example.final1.dto.AssignmentResponseDTO;
import com.example.final1.models.Assignment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AssignmentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "lesson", ignore = true)
    Assignment toEntity(AssignmentRequestDTO dto);

    @Mapping(target = "lessonId", source = "lesson.id")
    @Mapping(target = "lessonTitle", source = "lesson.title")
    AssignmentResponseDTO toDto(Assignment assignment);
}