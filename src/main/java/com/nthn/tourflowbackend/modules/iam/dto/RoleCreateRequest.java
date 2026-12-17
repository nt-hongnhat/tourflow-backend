package com.nthn.tourflowbackend.modules.iam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoleCreateRequest(
    @NotBlank @Size(max = 45) String code,
    @NotBlank @Size(max = 100) String name,
    String description) {}
