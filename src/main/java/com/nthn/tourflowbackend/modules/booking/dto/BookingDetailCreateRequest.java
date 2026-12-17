package com.nthn.tourflowbackend.modules.booking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookingDetailCreateRequest(
    @NotNull @Positive Integer tourTicketId,
    @NotNull @Positive Integer quantity) {}
