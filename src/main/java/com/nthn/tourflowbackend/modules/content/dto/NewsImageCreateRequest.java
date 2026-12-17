package com.nthn.tourflowbackend.modules.content.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record NewsImageCreateRequest(
    @NotNull @Positive Integer newsId,
    @NotBlank @Size(max = 500) String imageUrl,
    @PositiveOrZero Integer sortOrder) {}
