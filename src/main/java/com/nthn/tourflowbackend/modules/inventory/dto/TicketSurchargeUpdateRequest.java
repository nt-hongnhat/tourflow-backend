package com.nthn.tourflowbackend.modules.inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TicketSurchargeUpdateRequest(
    @NotNull @Positive Integer tourTicketId,
    @NotNull @Positive Integer surchargeId) {}
