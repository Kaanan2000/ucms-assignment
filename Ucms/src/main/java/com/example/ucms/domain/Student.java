package com.example.ucms.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "students", uniqueConstraints = {
        @UniqueConstraint(name = "uk_student_index", columnNames = {"indexNo"}),
        @UniqueConstraint(name = "uk_student_email", columnNames = {"email"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 32)
    private String indexNo; // e.g., 21CS1234

    @NotBlank @Size(max = 255)
    private String name;

    @Email @NotBlank @Size(max = 255)
    private String email;
}
