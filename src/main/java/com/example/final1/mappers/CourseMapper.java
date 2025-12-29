package com.example.final1.mappers;

import com.example.final1.dto.CourseRequestDTO;
import com.example.final1.dto.CourseResponseDTO;
import com.example.final1.models.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "instructor", ignore = true)
    @Mapping(target = "lessons", ignore = true)
    Course toEntity(CourseRequestDTO dto);

    @Mapping(target = "instructorId", source = "instructor.id")
    @Mapping(target = "instructorName", source = "instructor.fullName")
    CourseResponseDTO toDto(Course course);
}