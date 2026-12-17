package com.nthn.tourflowbackend.modules.iam.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AccountCreateRequest(
    @NotBlank @Size(max = 50) String username,
    @NotBlank @Size(min = 8, max = 100) String password,
    @NotBlank @Email @Size(max = 100) String email,
    String avatarUrl) {}
