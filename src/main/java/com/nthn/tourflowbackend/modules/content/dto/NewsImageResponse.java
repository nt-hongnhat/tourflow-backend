package com.nthn.tourflowbackend.modules.content.dto;

import java.time.LocalDateTime;

public record NewsImageResponse(
    Integer id,
    Integer newsId,
    String imageUrl,
    Integer sortOrder,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
