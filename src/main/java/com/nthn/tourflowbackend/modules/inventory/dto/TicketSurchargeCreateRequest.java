package com.nthn.tourflowbackend.modules.inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TicketSurchargeCreateRequest(
    @NotNull @Positive Integer tourTicketId,
    @NotNull @Positive Integer surchargeId) {}
