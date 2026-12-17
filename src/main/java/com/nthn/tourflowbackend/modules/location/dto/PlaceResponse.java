package com.nthn.tourflowbackend.modules.location.dto;

import java.time.LocalDateTime;

public record PlaceResponse(
    Integer id,
    Integer districtId,
    String name,
    String address,
    String description,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
