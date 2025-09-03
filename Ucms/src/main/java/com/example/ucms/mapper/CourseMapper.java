package com.example.ucms.mapper;

import com.example.ucms.domain.Course;
import com.example.ucms.dto.CourseCreateRequest;
import com.example.ucms.dto.CourseDto;
import com.example.ucms.dto.CourseUpdateRequest;

public class CourseMapper {
    public static CourseDto toDto(Course c) {
        return new CourseDto(c.getId(), c.getCode(), c.getTitle(), c.getCredits(), c.getCapacity());
    }

    public static Course fromCreate(CourseCreateRequest r) {
        return Course.builder()
                .code(r.code())
                .title(r.title())
                .credits(r.credits())
                .capacity(r.capacity())
                .build();
    }

    public static void applyUpdate(Course c, CourseUpdateRequest r) {
        c.setTitle(r.title());
        c.setCredits(r.credits());
        c.setCapacity(r.capacity());
    }
}
