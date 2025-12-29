package com.example.final1.services.impl;

import com.example.final1.models.Assignment;
import com.example.final1.models.Lesson;
import com.example.final1.models.User;
import com.example.final1.repositories.AssignmentRepository;
import com.example.final1.services.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;

    @Override
    public Assignment createAssignment(Assignment assignment, Lesson lesson, User instructor) {
        // Проверяем, что пользователь - инструктор курса
        if (!lesson.getCourse().getInstructor().getId().equals(instructor.getId())) {
            throw new RuntimeException("Not instructor of this course");
        }

        assignment.setLesson(lesson);
        return assignmentRepository.save(assignment); // ДОБАВЛЕНО: return statement
    }

    @Override
    public List<Assignment> getAssignmentsByLesson(Lesson lesson) {
        return assignmentRepository.findByLesson(lesson); // ДОБАВЛЕНО: return statement
    }

    @Override
    public void deleteAssignment(Long assignmentId, User instructor) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        if (!assignment.getLesson().getCourse().getInstructor().getId().equals(instructor.getId())) {
            throw new RuntimeException("Not instructor of this course");
        }

        assignmentRepository.delete(assignment);
    }
}

//package com.example.final1.services.impl;
//
//import com.example.final1.dto.AssignmentRequestDTO;
//import com.example.final1.dto.AssignmentResponseDTO;
//import com.example.final1.mapper.AssignmentMapper;
//import com.example.final1.models.Assignment;
//import com.example.final1.models.Lesson;
//import com.example.final1.models.User;
//import com.example.final1.repositories.AssignmentRepository;
//import com.example.final1.repositories.LessonRepository;
//import com.example.final1.services.AssignmentService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class AssignmentServiceImpl implements AssignmentService {
//
//    private final AssignmentRepository assignmentRepository;
//    private final LessonRepository lessonRepository;
//    private final AssignmentMapper assignmentMapper;
//
//    @Override
//    @Transactional
//    public AssignmentResponseDTO createAssignment(Long lessonId, AssignmentRequestDTO request, User instructor) {
//        Lesson lesson = lessonRepository.findById(lessonId)
//                .orElseThrow(() -> new RuntimeException("Lesson not found"));
//
//        // Проверка прав
//        if (!lesson.getCourse().getInstructor().getId().equals(instructor.getId())) {
//            throw new RuntimeException("Not authorized to create assignment for this lesson");
//        }
//
//        Assignment assignment = assignmentMapper.toEntity(request);
//        assignment.setLesson(lesson);
//
//        Assignment savedAssignment = assignmentRepository.save(assignment);
//        return assignmentMapper.toDto(savedAssignment);
//    }
//
//    @Override
//    public AssignmentResponseDTO getAssignmentById(Long id) {
//        Assignment assignment = assignmentRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Assignment not found"));
//        return assignmentMapper.toDto(assignment);
//    }
//
//    @Override
//    public List<AssignmentResponseDTO> getAssignmentsByLessonId(Long lessonId) {
//        Lesson lesson = lessonRepository.findById(lessonId)
//                .orElseThrow(() -> new RuntimeException("Lesson not found"));
//
//        return assignmentRepository.findByLesson(lesson).stream()
//                .map(assignmentMapper::toDto)
//                .toList();
//    }
//
//    @Override
//    @Transactional
//    public AssignmentResponseDTO updateAssignment(Long id, AssignmentRequestDTO request, User instructor) {
//        Assignment assignment = assignmentRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Assignment not found"));
//
//        if (!assignment.getLesson().getCourse().getInstructor().getId().equals(instructor.getId()) &&
//                !instructor.getPermissions().stream().anyMatch(p -> p.getRole().equals("ROLE_ADMIN"))) {
//            throw new RuntimeException("Not authorized to update this assignment");
//        }
//
//        assignment.setTitle(request.getTitle());
//        assignment.setDescription(request.getDescription());
//        assignment.setMaxScore(request.getMaxScore());
//        assignment.setDueDate(request.getDueDate());
//
//        Assignment updatedAssignment = assignmentRepository.save(assignment);
//        return assignmentMapper.toDto(updatedAssignment);
//    }
//
//    @Override
//    @Transactional
//    public void deleteAssignment(Long id, User user) {
//        Assignment assignment = assignmentRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Assignment not found"));
//
//        if (!assignment.getLesson().getCourse().getInstructor().getId().equals(user.getId()) &&
//                !user.getPermissions().stream().anyMatch(p -> p.getRole().equals("ROLE_ADMIN"))) {
//            throw new RuntimeException("Not authorized to delete this assignment");
//        }
//
//        assignmentRepository.delete(assignment);
//    }
//}