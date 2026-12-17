package com.nthn.tourflowbackend.modules.booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record BookingUpdateRequest(
    @NotNull @Positive Integer customerId,
    @NotNull LocalDateTime bookingDate,
    @Size(max = 500) String note,
    @NotBlank @Size(max = 30) String paymentStatus) {}
