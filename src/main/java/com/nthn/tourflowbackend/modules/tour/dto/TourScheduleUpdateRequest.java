package com.nthn.tourflowbackend.modules.tour.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TourScheduleUpdateRequest(
    @NotNull @Positive Integer tourId,
    @NotNull @Min(1) Integer dayNumber,
    @NotBlank @Size(max = 255) String title,
    String description) {}
