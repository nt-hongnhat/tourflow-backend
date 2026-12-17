package com.nthn.tourflowbackend.modules.iam.dto;

import java.time.LocalDateTime;

public record AccountRoleResponse(
    Integer accountId,
    Integer roleId,
    LocalDateTime assignedAt,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
