package com.nthn.tourflowbackend.modules.inventory.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TourDepartureResponse(
    Integer id,
    Integer tourId,
    LocalDate departureDate,
    LocalDate returnDate,
    Integer maxSlot,
    Integer availableSlot,
    String status,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
