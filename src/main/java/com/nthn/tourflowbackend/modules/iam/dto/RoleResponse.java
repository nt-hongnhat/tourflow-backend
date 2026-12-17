package com.nthn.tourflowbackend.modules.iam.dto;

import java.time.LocalDateTime;

public record RoleResponse(
    Integer id,
    String code,
    String name,
    String description,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
