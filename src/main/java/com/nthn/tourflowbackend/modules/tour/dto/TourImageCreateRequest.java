package com.nthn.tourflowbackend.modules.tour.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record TourImageCreateRequest(
    @NotNull @Positive Integer tourId,
    @NotBlank @Size(max = 500) String imageUrl,
    @PositiveOrZero Integer sortOrder) {}
