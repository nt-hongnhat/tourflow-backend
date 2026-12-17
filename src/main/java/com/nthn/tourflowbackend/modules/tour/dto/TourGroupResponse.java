package com.nthn.tourflowbackend.modules.tour.dto;

import java.time.LocalDateTime;

public record TourGroupResponse(
    Integer id,
    Integer categoryId,
    String name,
    String slug,
    String description,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
