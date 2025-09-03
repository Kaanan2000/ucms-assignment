package com.example.ucms.dto;

import com.example.ucms.domain.EnrollmentStatus;
import com.example.ucms.domain.Grade;

public record EnrollmentDto(
        Long id,
        Long studentId,
        Long courseId,
        String semester,
        EnrollmentStatus status,
        Grade grade
) {}
