package com.nthn.tourflowbackend.modules.booking.dto;

import java.time.LocalDateTime;
import java.util.List;

public record BookingResponse(
    Integer id,
    Integer customerId,
    LocalDateTime bookingDate,
    String note,
    String paymentStatus,
    List<BookingDetailResponse> items,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
