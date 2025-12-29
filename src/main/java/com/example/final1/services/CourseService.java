package com.example.final1.services;

import com.example.final1.models.Course;
import com.example.final1.models.User;
import java.util.List;

public interface CourseService {
    List<Course> getAllCourses();
    Course getCourseById(Long id);
    Course createCourse(Course course, User instructor);
    List<Course> getCoursesByInstructor(User instructor);
    void deleteCourse(Long courseId, User instructor);
}

