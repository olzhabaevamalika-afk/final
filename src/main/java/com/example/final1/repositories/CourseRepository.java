package com.example.final1.repositories;

import com.example.final1.models.Course;
import com.example.final1.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructor(User instructor);
}