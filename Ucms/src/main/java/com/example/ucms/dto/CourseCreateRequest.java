package com.example.ucms.dto;

import jakarta.validation.constraints.*;

public record CourseCreateRequest(
        @NotBlank @Size(max = 32) String code,
        @NotBlank @Size(max = 255) String title,
        @Min(0) @Max(30) int credits,
        @Min(1) @Max(1000) int capacity
) {}
