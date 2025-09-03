package com.example.ucms.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "courses", uniqueConstraints = {
        @UniqueConstraint(name = "uk_course_code", columnNames = {"code"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 32)
    private String code; // e.g., CS101

    @NotBlank @Size(max = 255)
    private String title;

    @Min(0) @Max(30)
    private int credits;

    @Min(1) @Max(1000)
    private int capacity;
}
