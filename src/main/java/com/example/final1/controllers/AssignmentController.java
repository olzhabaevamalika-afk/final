package com.example.final1.controllers;

import com.example.final1.models.Assignment;
import com.example.final1.models.Lesson;
import com.example.final1.models.User;
import com.example.final1.services.AssignmentService;
import com.example.final1.services.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses/{courseId}/lessons/{lessonId}/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final LessonService lessonService;

    @GetMapping
    public String assignmentsPage(@PathVariable Long courseId,
                                  @PathVariable Long lessonId,
                                  Model model) {
        Lesson lesson = lessonService.getLessonById(lessonId);
        model.addAttribute("lesson", lesson);
        model.addAttribute("assignments", assignmentService.getAssignmentsByLesson(lesson));
        return "assignments/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String createAssignmentPage(@PathVariable Long lessonId, Model model) {
        model.addAttribute("lessonId", lessonId);
        return "assignments/create";
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String createAssignment(@PathVariable Long lessonId,
                                   @RequestParam String title,
                                   @RequestParam String description,
                                   @RequestParam Integer maxScore,
                                   @AuthenticationPrincipal User instructor) {
        Lesson lesson = lessonService.getLessonById(lessonId);

        Assignment assignment = new Assignment();
        assignment.setTitle(title);
        assignment.setDescription(description);
        assignment.setMaxScore(maxScore);

        assignmentService.createAssignment(assignment, lesson, instructor);
        return "redirect:/courses/" + lesson.getCourse().getId() + "/lessons/" + lessonId + "/assignments";
    }
}

