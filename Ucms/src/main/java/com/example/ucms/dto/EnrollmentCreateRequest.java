package com.example.ucms.dto;

import jakarta.validation.constraints.*;

public record EnrollmentCreateRequest(
        @NotNull Long studentId,
        @NotNull Long courseId,
        @NotBlank @Size(max = 16) String semester
) {}
