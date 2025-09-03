package com.example.ucms.dto;

import jakarta.validation.constraints.*;

public record StudentUpdateRequest(
        @NotBlank @Size(max = 255) String name,
        @Email @NotBlank @Size(max = 255) String email
) {}
