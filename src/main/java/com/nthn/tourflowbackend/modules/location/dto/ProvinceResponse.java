package com.nthn.tourflowbackend.modules.location.dto;

import java.time.LocalDateTime;

public record ProvinceResponse(
    Integer id,
    String name,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
