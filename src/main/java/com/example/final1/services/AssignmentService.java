package com.example.final1.services;

import com.example.final1.models.Assignment;
import com.example.final1.models.Lesson;
import com.example.final1.models.User;
import java.util.List;

public interface AssignmentService {
    Assignment createAssignment(Assignment assignment, Lesson lesson, User instructor);
    List<Assignment> getAssignmentsByLesson(Lesson lesson);
    void deleteAssignment(Long assignmentId, User instructor);
}

