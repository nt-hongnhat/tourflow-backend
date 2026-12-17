package com.nthn.tourflowbackend.modules.iam.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RolePermissionUpdateRequest(
    @NotNull @Positive Integer roleId,
    @NotNull @Positive Integer permissionId) {}
