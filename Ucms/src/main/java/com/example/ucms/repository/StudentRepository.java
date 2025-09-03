package com.example.ucms.repository;

import com.example.ucms.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByIndexNo(String indexNo);
}
