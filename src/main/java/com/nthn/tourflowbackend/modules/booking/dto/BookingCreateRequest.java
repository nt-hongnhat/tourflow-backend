package com.nthn.tourflowbackend.modules.booking.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

public record BookingCreateRequest(
    @NotNull @Positive Integer customerId,
    @NotNull LocalDateTime bookingDate,
    @Size(max = 500) String note,
    @NotBlank @Size(max = 30) String paymentStatus,
    @NotEmpty List<@NotNull @Valid BookingDetailCreateRequest> items) {}
