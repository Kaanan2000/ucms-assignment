package com.example.ucms.mapper;

import com.example.ucms.domain.Enrollment;
import com.example.ucms.dto.EnrollmentDto;

public class EnrollmentMapper {
    public static EnrollmentDto toDto(Enrollment e) {
        return new EnrollmentDto(
                e.getId(),
                e.getStudent().getId(),
                e.getCourse().getId(),
                e.getSemester(),
                e.getStatus(),
                e.getGrade()
        );
    }
}
