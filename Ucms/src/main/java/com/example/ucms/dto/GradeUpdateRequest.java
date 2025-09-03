package com.example.ucms.dto;

import com.example.ucms.domain.Grade;
import jakarta.validation.constraints.NotNull;

public record GradeUpdateRequest(@NotNull Grade grade) {}
