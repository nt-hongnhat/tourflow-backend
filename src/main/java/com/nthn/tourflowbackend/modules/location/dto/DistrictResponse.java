package com.nthn.tourflowbackend.modules.location.dto;

import java.time.LocalDateTime;

public record DistrictResponse(
    Integer id,
    Integer provinceId,
    String name,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
