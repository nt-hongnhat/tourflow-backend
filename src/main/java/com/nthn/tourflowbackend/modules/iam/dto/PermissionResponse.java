package com.nthn.tourflowbackend.modules.iam.dto;

import java.time.LocalDateTime;

public record PermissionResponse(
    Integer id,
    String code,
    String name,
    String module,
    String description,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
