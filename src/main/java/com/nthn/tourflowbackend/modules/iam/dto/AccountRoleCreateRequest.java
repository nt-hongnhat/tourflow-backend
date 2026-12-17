package com.nthn.tourflowbackend.modules.iam.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

public record AccountRoleCreateRequest(
    @NotNull @Positive Integer accountId,
    @NotNull @Positive Integer roleId,
    LocalDateTime assignedAt) {}
