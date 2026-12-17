package com.nthn.tourflowbackend.modules.content.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record NewsUpdateRequest(
    @Positive Integer tourGroupId,
    @NotBlank @Size(max = 255) String title,
    String description,
    @NotNull Boolean active) {}
