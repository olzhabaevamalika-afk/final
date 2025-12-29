package com.example.final1.services;

import com.example.final1.models.Course;
import com.example.final1.models.Lesson;
import com.example.final1.models.User;
import java.util.List;

public interface LessonService {
    List<Lesson> getLessonsByCourse(Course course);
    Lesson createLesson(Lesson lesson, Course course, User instructor);
    Lesson getLessonById(Long id);
}

