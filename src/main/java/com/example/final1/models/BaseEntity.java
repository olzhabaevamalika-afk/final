//package com.example.final1.models;
//
//import lombok.Getter;
//import lombok.Setter;
//import jakarta.persistence.Column;
//import jakarta.persistence.Id;
//import jakarta.persistence.MappedSuperclass;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//
//@MappedSuperclass
//@Getter
//@Setter
//public class BaseEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id")
//    private Long id;
//}

package com.example.final1.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
