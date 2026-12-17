package com.nthn.tourflowbackend.modules.iam.dto;

import java.time.LocalDateTime;

public record AccountResponse(
    Integer id,
    String username,
    String email,
    String avatarUrl,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
