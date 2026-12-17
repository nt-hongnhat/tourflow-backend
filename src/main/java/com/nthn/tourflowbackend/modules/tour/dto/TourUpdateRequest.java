package com.nthn.tourflowbackend.modules.tour.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TourUpdateRequest(
    @NotNull @Positive Integer tourGroupId,
    @Positive Integer departurePlaceId,
    @Positive Integer destinationPlaceId,
    @NotBlank @Size(max = 255) String name,
    @NotNull @Min(0) Integer days,
    @NotNull @Min(0) Integer nights,
    @Size(max = 100) String transport,
    String description,
    @NotNull Boolean active) {}
