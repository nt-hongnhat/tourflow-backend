package com.nthn.tourflowbackend.modules.location.dto;

import java.time.LocalDateTime;

public record PlaceImageResponse(
    Integer id,
    Integer placeId,
    String imageUrl,
    Integer sortOrder,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
