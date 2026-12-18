package com.nthn.tourflowbackend.modules.iam.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @NotBlank String usernameOrEmail, @NotBlank String password) {}
