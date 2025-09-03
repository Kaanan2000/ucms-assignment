package com.example.ucms.service;

import com.example.ucms.domain.*;
import com.example.ucms.dto.*;
import com.example.ucms.mapper.EnrollmentMapper;
import com.example.ucms.repository.CourseRepository;
import com.example.ucms.repository.EnrollmentRepository;
import com.example.ucms.repository.StudentRepository;
import com.example.ucms.web.error.BadRequestException;
import com.example.ucms.web.error.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class EnrollmentService {
    private final EnrollmentRepository enrollRepo;
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public Page<EnrollmentDto> list(Long courseId, Long studentId, String semester, Pageable pageable) {
        if (courseId != null) {
            return enrollRepo.findByCourse_Id(courseId, pageable).map(EnrollmentMapper::toDto);
        }
        if (studentId != null) {
            return enrollRepo.findByStudent_Id(studentId, pageable).map(EnrollmentMapper::toDto);
        }
        if (semester != null) {
            return enrollRepo.findBySemester(semester, pageable).map(EnrollmentMapper::toDto);
        }
        return enrollRepo.findAll(pageable).map(EnrollmentMapper::toDto);
    }

    public EnrollmentDto create(EnrollmentCreateRequest req) {
        Student s = studentRepo.findById(req.studentId())
                .orElseThrow(() -> new NotFoundException("Student not found: " + req.studentId()));
        Course c = courseRepo.findById(req.courseId())
                .orElseThrow(() -> new NotFoundException("Course not found: " + req.courseId()));

        if (enrollRepo.existsByStudent_IdAndCourse_IdAndSemester(s.getId(), c.getId(), req.semester())) {
            throw new BadRequestException("Student already enrolled for this course & semester");
        }

        long current = enrollRepo.countByCourse_IdAndSemester(c.getId(), req.semester());
        if (current >= c.getCapacity()) {
            throw new BadRequestException("Course capacity reached for semester " + req.semester());
        }

        Enrollment e = Enrollment.builder()
                .student(s)
                .course(c)
                .semester(req.semester())
                .status(EnrollmentStatus.ENROLLED)
                .grade(null)
                .build();

        e = enrollRepo.save(e);
        return EnrollmentMapper.toDto(e);
    }

    public EnrollmentDto updateGrade(Long enrollmentId, GradeUpdateRequest req) {
        Enrollment e = enrollRepo.findById(enrollmentId)
                .orElseThrow(() -> new NotFoundException("Enrollment not found: " + enrollmentId));
        e.setGrade(req.grade());
        return EnrollmentMapper.toDto(e);
    }

    public void delete(Long id) {
        if (!enrollRepo.existsById(id)) throw new NotFoundException("Enrollment not found: " + id);
        enrollRepo.deleteById(id);
    }
}
