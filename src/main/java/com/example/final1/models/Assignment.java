package com.example.final1.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "assignments")
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private Integer maxScore = 100;
    private LocalDateTime dueDate;

    @ManyToOne
    private Lesson lesson;

    @PrePersist
    public void prePersist() {
        if (dueDate == null) {
            dueDate = LocalDateTime.now().plusDays(7);
        }
    }
}