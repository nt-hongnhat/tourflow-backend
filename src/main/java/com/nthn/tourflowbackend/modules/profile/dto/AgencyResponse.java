package com.nthn.tourflowbackend.modules.profile.dto;

import java.time.LocalDateTime;

public record AgencyResponse(
    Integer id,
    String name,
    String phone,
    String address,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
