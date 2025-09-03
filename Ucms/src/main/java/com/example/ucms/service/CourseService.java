package com.example.ucms.service;

import com.example.ucms.domain.Course;
import com.example.ucms.dto.*;
import com.example.ucms.mapper.CourseMapper;
import com.example.ucms.repository.CourseRepository;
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
public class CourseService {
    private final CourseRepository repo;

    public Page<CourseDto> list(Pageable pageable) {
        return repo.findAll(pageable).map(CourseMapper::toDto);
    }

    public CourseDto get(Long id) {
        Course c = repo.findById(id).orElseThrow(() -> new NotFoundException("Course not found: " + id));
        return CourseMapper.toDto(c);
    }

    public CourseDto create(CourseCreateRequest req) {
        repo.findByCode(req.code()).ifPresent(c -> {
            throw new BadRequestException("Course code already exists: " + c.getCode());
        });
        Course saved = repo.save(CourseMapper.fromCreate(req));
        return CourseMapper.toDto(saved);
    }

    public CourseDto update(Long id, CourseUpdateRequest req) {
        Course c = repo.findById(id).orElseThrow(() -> new NotFoundException("Course not found: " + id));
        CourseMapper.applyUpdate(c, req);
        return CourseMapper.toDto(c);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Course not found: " + id);
        repo.deleteById(id);
    }
}
