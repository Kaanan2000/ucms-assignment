package com.example.ucms.web;

import com.example.ucms.dto.*;
import com.example.ucms.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {
    private final EnrollmentService service;

    @GetMapping
    public Page<EnrollmentDto> list(
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) Long studentId,
            @RequestParam(required = false) String semester,
            Pageable pageable
                                   ) {
        return service.list(courseId, studentId, semester, pageable);
    }

    @PostMapping
    public EnrollmentDto create(@Valid @RequestBody EnrollmentCreateRequest req) {
        return service.create(req);
    }

    @PatchMapping("/{id}/grade")
    public EnrollmentDto updateGrade(@PathVariable Long id, @Valid @RequestBody GradeUpdateRequest req) {
        return service.updateGrade(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
