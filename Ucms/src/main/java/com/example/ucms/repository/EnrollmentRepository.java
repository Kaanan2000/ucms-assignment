package com.example.ucms.repository;

import com.example.ucms.domain.Enrollment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudent_IdAndCourse_IdAndSemester(Long studentId, Long courseId, String semester);
    long countByCourse_IdAndSemester(Long courseId, String semester);
    Page<Enrollment> findByCourse_Id(Long courseId, Pageable pageable);
    Page<Enrollment> findByStudent_Id(Long studentId, Pageable pageable);
    Page<Enrollment> findBySemester(String semester, Pageable pageable);
}
