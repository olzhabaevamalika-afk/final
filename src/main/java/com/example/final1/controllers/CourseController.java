
package com.example.final1.controllers;

import com.example.final1.models.Course;
import com.example.final1.models.User;
import com.example.final1.services.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public String coursesPage(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "courses/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String createCoursePage() {
        return "courses/create";
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String createCourse(@RequestParam String title,
                               @RequestParam String description,
                               @AuthenticationPrincipal User instructor) {
        Course course = new Course();
        course.setTitle(title);
        course.setDescription(description);
        courseService.createCourse(course, instructor);
        return "redirect:/courses";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public String deleteCourse(@PathVariable Long id,
                               @AuthenticationPrincipal User instructor) {
        courseService.deleteCourse(id, instructor);
        return "redirect:/courses";
    }
}

