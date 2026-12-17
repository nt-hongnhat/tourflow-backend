package com.nthn.tourflowbackend.modules.location.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record PlaceImageUpdateRequest(
    @NotNull @Positive Integer placeId,
    @NotBlank @Size(max = 500) String imageUrl,
    @PositiveOrZero Integer sortOrder) {}
