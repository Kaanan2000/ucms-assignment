package com.example.ucms.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "enrollments", uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_enroll_student_course_sem",
                columnNames = {"student_id", "course_id", "semester"}
        )
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @NotBlank @Size(max = 16)
    private String semester; // e.g., 2025S1

    @Enumerated(EnumType.STRING)
    private EnrollmentStatus status;

    @Enumerated(EnumType.STRING)
    private Grade grade; // nullable until graded
}
