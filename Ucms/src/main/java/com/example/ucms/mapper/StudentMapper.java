package com.example.ucms.mapper;

import com.example.ucms.domain.Student;
import com.example.ucms.dto.StudentCreateRequest;
import com.example.ucms.dto.StudentDto;
import com.example.ucms.dto.StudentUpdateRequest;

public class StudentMapper {
    public static StudentDto toDto(Student s) {
        return new StudentDto(s.getId(), s.getIndexNo(), s.getName(), s.getEmail());
    }

    public static Student fromCreate(StudentCreateRequest r) {
        return Student.builder()
                .indexNo(r.indexNo())
                .name(r.name())
                .email(r.email())
                .build();
    }

    public static void applyUpdate(Student s, StudentUpdateRequest r) {
        s.setName(r.name());
        s.setEmail(r.email());
    }
}
