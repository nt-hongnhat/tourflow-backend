package com.nthn.tourflowbackend.modules.iam.dto;

import java.time.LocalDateTime;

public record RolePermissionResponse(
    Integer roleId,
    Integer permissionId,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
