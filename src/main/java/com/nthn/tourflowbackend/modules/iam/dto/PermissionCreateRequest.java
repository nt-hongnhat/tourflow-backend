package com.nthn.tourflowbackend.modules.iam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PermissionCreateRequest(
    @NotBlank @Size(max = 100) String code,
    @NotBlank @Size(max = 100) String name,
    @Size(max = 45) String module,
    String description) {}
