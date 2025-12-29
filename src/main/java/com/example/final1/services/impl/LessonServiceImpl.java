package com.example.final1.services.impl;

import com.example.final1.models.Course;
import com.example.final1.models.Lesson;
import com.example.final1.models.User;
import com.example.final1.repositories.LessonRepository;
import com.example.final1.services.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;

    @Override
    public List<Lesson> getLessonsByCourse(Course course) {
        return lessonRepository.findByCourse(course);
    }

    @Override
    public Lesson createLesson(Lesson lesson, Course course, User instructor) {
        if (!course.getInstructor().getId().equals(instructor.getId())) {
            throw new RuntimeException("Not instructor of this course");
        }
        lesson.setCourse(course);
        return lessonRepository.save(lesson);
    }

    @Override
    public Lesson getLessonById(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
    }
}


//package com.example.final1.services.impl;
//
//import com.example.final1.dto.LessonRequestDTO;
//import com.example.final1.dto.LessonResponseDTO;
//import com.example.final1.mapper.LessonMapper;
//import com.example.final1.models.Course;
//import com.example.final1.models.Lesson;
//import com.example.final1.models.User;
//import com.example.final1.repositories.CourseRepository;
//import com.example.final1.repositories.LessonRepository;
//import com.example.final1.services.LessonService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class LessonServiceImpl implements LessonService {
//
//    private final LessonRepository lessonRepository;
//    private final CourseRepository courseRepository;
//    private final LessonMapper lessonMapper;
//
//    @Override
//    @Transactional
//    public LessonResponseDTO createLesson(Long courseId, LessonRequestDTO request, User instructor) {
//        Course course = courseRepository.findById(courseId)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//
//        // Проверка прав
//        if (!course.getInstructor().getId().equals(instructor.getId())) {
//            throw new RuntimeException("Not authorized to create lesson for this course");
//        }
//
//        Lesson lesson = lessonMapper.toEntity(request);
//        lesson.setCourse(course);
//
//        Lesson savedLesson = lessonRepository.save(lesson);
//        return lessonMapper.toDto(savedLesson);
//    }
//
//    @Override
//    public LessonResponseDTO getLessonById(Long id) {
//        Lesson lesson = lessonRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Lesson not found"));
//        return lessonMapper.toDto(lesson);
//    }
//
//    @Override
//    public List<LessonResponseDTO> getLessonsByCourseId(Long courseId) {
//        Course course = courseRepository.findById(courseId)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//
//        return lessonRepository.findByCourse(course).stream()
//                .map(lessonMapper::toDto)
//                .toList();
//    }
//
//    @Override
//    @Transactional
//    public LessonResponseDTO updateLesson(Long id, LessonRequestDTO request, User instructor) {
//        Lesson lesson = lessonRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Lesson not found"));
//
//        // Проверка прав
//        if (!lesson.getCourse().getInstructor().getId().equals(instructor.getId()) &&
//                !instructor.getPermissions().stream().anyMatch(p -> p.getRole().equals("ROLE_ADMIN"))) {
//            throw new RuntimeException("Not authorized to update this lesson");
//        }
//
//        lesson.setTitle(request.getTitle());
//        lesson.setContent(request.getContent());
//
//        Lesson updatedLesson = lessonRepository.save(lesson);
//        return lessonMapper.toDto(updatedLesson);
//    }
//
//    @Override
//    @Transactional
//    public void deleteLesson(Long id, User user) {
//        Lesson lesson = lessonRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Lesson not found"));
//
//        // Проверка прав
//        if (!lesson.getCourse().getInstructor().getId().equals(user.getId()) &&
//                !user.getPermissions().stream().anyMatch(p -> p.getRole().equals("ROLE_ADMIN"))) {
//            throw new RuntimeException("Not authorized to delete this lesson");
//        }
//
//        lessonRepository.delete(lesson);
//    }
//}