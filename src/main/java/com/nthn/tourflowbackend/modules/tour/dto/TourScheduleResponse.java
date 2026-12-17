package com.nthn.tourflowbackend.modules.tour.dto;

import java.time.LocalDateTime;

public record TourScheduleResponse(
    Integer id,
    Integer tourId,
    Integer dayNumber,
    String title,
    String description,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
