package com.example.ucms.service;

import com.example.ucms.domain.Student;
import com.example.ucms.dto.*;
import com.example.ucms.mapper.StudentMapper;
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
public class StudentService {
    private final StudentRepository repo;

    public Page<StudentDto> list(Pageable pageable) {
        return repo.findAll(pageable).map(StudentMapper::toDto);
    }

    public StudentDto get(Long id) {
        Student s = repo.findById(id).orElseThrow(() -> new NotFoundException("Student not found: " + id));
        return StudentMapper.toDto(s);
    }

    public StudentDto create(StudentCreateRequest req) {
        repo.findByIndexNo(req.indexNo()).ifPresent(s -> {
            throw new BadRequestException("Index number already exists: " + s.getIndexNo());
        });
        Student saved = repo.save(StudentMapper.fromCreate(req));
        return StudentMapper.toDto(saved);
    }

    public StudentDto update(Long id, StudentUpdateRequest req) {
        Student s = repo.findById(id).orElseThrow(() -> new NotFoundException("Student not found: " + id));
        StudentMapper.applyUpdate(s, req);
        return StudentMapper.toDto(s);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Student not found: " + id);
        repo.deleteById(id);
    }
}
