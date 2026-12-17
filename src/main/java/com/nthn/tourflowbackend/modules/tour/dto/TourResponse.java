package com.nthn.tourflowbackend.modules.tour.dto;

import java.time.LocalDateTime;

public record TourResponse(
    Integer id,
    Integer tourGroupId,
    Integer departurePlaceId,
    Integer destinationPlaceId,
    String name,
    Integer days,
    Integer nights,
    String transport,
    String description,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
