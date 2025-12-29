package com.example.final1.controllers;

import com.example.final1.models.Course;
import com.example.final1.models.Lesson;
import com.example.final1.models.User;
import com.example.final1.services.CourseService;
import com.example.final1.services.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses/{courseId}/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;
    private final CourseService courseService;

    @GetMapping
    public String lessonsPage(@PathVariable Long courseId, Model model) {
        Course course = courseService.getCourseById(courseId);
        model.addAttribute("course", course);
        model.addAttribute("lessons", lessonService.getLessonsByCourse(course));
        return "lessons/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String createLessonPage(@PathVariable Long courseId, Model model) {
        model.addAttribute("courseId", courseId);
        return "lessons/create";
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String createLesson(@PathVariable Long courseId,
                               @RequestParam String title,
                               @RequestParam String content,
                               @AuthenticationPrincipal User instructor) {
        Course course = courseService.getCourseById(courseId);
        Lesson lesson = new Lesson();
        lesson.setTitle(title);
        lesson.setContent(content);
        lessonService.createLesson(lesson, course, instructor);
        return "redirect:/courses/" + courseId + "/lessons";
    }
}

//
//package com.example.final1.controllers;
//
//import com.example.final1.dto.LessonRequestDTO;
//import com.example.final1.dto.LessonResponseDTO;
//import com.example.final1.services.LessonService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.web.bind.annotation.*;
//import com.example.final1.models.User;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/courses/{courseId}/lessons")
//@RequiredArgsConstructor
//public class LessonController {
//
//    private final LessonService lessonService;
//
//    @PostMapping
//    @PreAuthorize("hasRole('INSTRUCTOR')")
//    public ResponseEntity<LessonResponseDTO> createLesson(
//            @PathVariable Long courseId,
//            @RequestBody LessonRequestDTO request,
//            @AuthenticationPrincipal User instructor) {
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(lessonService.createLesson(courseId, request, instructor));
//    }
//
//    @GetMapping("/{lessonId}")
//    public ResponseEntity<LessonResponseDTO> getLesson(
//            @PathVariable Long courseId,
//            @PathVariable Long lessonId) {
//        return ResponseEntity.ok(lessonService.getLessonById(lessonId));
//    }
//
//    @GetMapping
//    public ResponseEntity<List<LessonResponseDTO>> getLessonsByCourse(
//            @PathVariable Long courseId) {
//        return ResponseEntity.ok(lessonService.getLessonsByCourseId(courseId));
//    }
//
//    @PutMapping("/{lessonId}")
//    @PreAuthorize("hasRole('INSTRUCTOR')")
//    public ResponseEntity<LessonResponseDTO> updateLesson(
//            @PathVariable Long courseId,
//            @PathVariable Long lessonId,
//            @RequestBody LessonRequestDTO request,
//            @AuthenticationPrincipal User instructor) {
//        return ResponseEntity.ok(lessonService.updateLesson(lessonId, request, instructor));
//    }
//
//    @DeleteMapping("/{lessonId}")
//    @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')")
//    public ResponseEntity<Void> deleteLesson(
//            @PathVariable Long courseId,
//            @PathVariable Long lessonId,
//            @AuthenticationPrincipal User user) {
//        lessonService.deleteLesson(lessonId, user);
//        return ResponseEntity.noContent().build();
//    }
//}