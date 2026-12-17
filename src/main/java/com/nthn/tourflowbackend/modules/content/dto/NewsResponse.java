package com.nthn.tourflowbackend.modules.content.dto;

import java.time.LocalDateTime;

public record NewsResponse(
    Integer id,
    Integer tourGroupId,
    String title,
    String description,
    Integer views,
    Integer likes,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
