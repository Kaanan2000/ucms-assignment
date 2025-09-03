package com.example.ucms.dto;

import jakarta.validation.constraints.*;

public record StudentCreateRequest(
        @NotBlank @Size(max = 32) String indexNo,
        @NotBlank @Size(max = 255) String name,
        @Email @NotBlank @Size(max = 255) String email
) {}
