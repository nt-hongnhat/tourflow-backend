package com.nthn.tourflowbackend.modules.booking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookingDetailResponse(
    Integer id,
    Integer bookingId,
    Integer tourTicketId,
    Integer quantity,
    BigDecimal unitPrice,
    BigDecimal surchargeAmount,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
