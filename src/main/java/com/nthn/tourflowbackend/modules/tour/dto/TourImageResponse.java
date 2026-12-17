package com.nthn.tourflowbackend.modules.tour.dto;

import java.time.LocalDateTime;

public record TourImageResponse(
    Integer id,
    Integer tourId,
    String imageUrl,
    Integer sortOrder,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
