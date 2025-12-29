package com.example.final1.repositories;

import com.example.final1.models.Assignment;
import com.example.final1.models.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByLesson(Lesson lesson);
}