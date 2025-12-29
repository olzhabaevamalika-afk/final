package com.example.final1.services.impl;

import com.example.final1.models.Course;
import com.example.final1.models.User;
import com.example.final1.repositories.CourseRepository;
import com.example.final1.services.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public Course createCourse(Course course, User instructor) {
        course.setInstructor(instructor);
        return courseRepository.save(course);
    }

    @Override
    public List<Course> getCoursesByInstructor(User instructor) {
        return courseRepository.findByInstructor(instructor);
    }


    @Override
    public void deleteCourse(Long courseId, User instructor) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // Проверяем, что удаляет именно инструктор курса
        if (!course.getInstructor().getId().equals(instructor.getId())) {
            throw new RuntimeException("Not authorized to delete this course");
        }

        courseRepository.delete(course);
    }
}



//package com.example.final1.services.impl;
//
//import com.example.final1.dto.CourseRequestDTO;
//import com.example.final1.dto.CourseResponseDTO;
//import com.example.final1.mapper.CourseMapper;
//import com.example.final1.models.Course;
//import com.example.final1.models.User;
//import com.example.final1.repositories.CourseRepository;
//import com.example.final1.repositories.UserRepository;
//import com.example.final1.services.CourseService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class CourseServiceImpl implements CourseService {
//
//    private final CourseRepository courseRepository;
//    private final UserRepository userRepository;
//    private final CourseMapper courseMapper;
//
//    @Override
//    @Transactional
//    public CourseResponseDTO createCourse(CourseRequestDTO request, User instructor) {
//        Course course = courseMapper.toEntity(request);
//        course.setInstructor(instructor);
//
//        Course savedCourse = courseRepository.save(course);
//        return courseMapper.toDto(savedCourse);
//    }
//
//    @Override
//    public CourseResponseDTO getCourseById(Long id) {
//        Course course = courseRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//        return courseMapper.toDto(course);
//    }
//
//    @Override
//    public List<CourseResponseDTO> getAllCourses() {
//        return courseRepository.findAll().stream()
//                .map(courseMapper::toDto)
//                .toList();
//    }
//
//    @Override
//    public List<CourseResponseDTO> getCoursesByInstructorId(Long instructorId) {
//        User instructor = userRepository.findById(instructorId)
//                .orElseThrow(() -> new RuntimeException("Instructor not found"));
//
//        return courseRepository.findByInstructor(instructor).stream()
//                .map(courseMapper::toDto)
//                .toList();
//    }
//
//    @Override
//    @Transactional
//    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO request, User instructor) {
//        Course course = courseRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//
//        // Проверка прав
//        if (!course.getInstructor().getId().equals(instructor.getId()) &&
//                !instructor.getPermissions().stream().anyMatch(p -> p.getRole().equals("ROLE_ADMIN"))) {
//            throw new RuntimeException("Not authorized to update this course");
//        }
//
//        course.setTitle(request.getTitle());
//        course.setDescription(request.getDescription());
//
//        Course updatedCourse = courseRepository.save(course);
//        return courseMapper.toDto(updatedCourse);
//    }
//
//    @Override
//    @Transactional
//    public void deleteCourse(Long id, User user) {
//        Course course = courseRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//
//        // Проверка прав
//        if (!course.getInstructor().getId().equals(user.getId()) &&
//                !user.getPermissions().stream().anyMatch(p -> p.getRole().equals("ROLE_ADMIN"))) {
//            throw new RuntimeException("Not authorized to delete this course");
//        }
//
//        courseRepository.delete(course);
//    }
//}