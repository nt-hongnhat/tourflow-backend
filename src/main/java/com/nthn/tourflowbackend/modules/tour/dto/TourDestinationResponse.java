package com.nthn.tourflowbackend.modules.tour.dto;

import java.time.LocalDateTime;

public record TourDestinationResponse(
    Integer tourId,
    Integer placeId,
    Integer visitOrder,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
