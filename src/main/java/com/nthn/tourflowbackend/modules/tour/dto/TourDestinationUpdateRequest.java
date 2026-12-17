package com.nthn.tourflowbackend.modules.tour.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record TourDestinationUpdateRequest(
    @NotNull @Positive Integer tourId,
    @NotNull @Positive Integer placeId,
    @PositiveOrZero Integer visitOrder) {}
