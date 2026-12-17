package com.nthn.tourflowbackend.modules.tour.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TourGroupUpdateRequest(
    @NotNull @Positive Integer categoryId,
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 120) String slug,
    String description) {}
