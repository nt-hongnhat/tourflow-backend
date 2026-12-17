package com.nthn.tourflowbackend.modules.tour.dto;

import java.time.LocalDateTime;

public record CategoryResponse(
    Integer id,
    String name,
    String slug,
    String description,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
