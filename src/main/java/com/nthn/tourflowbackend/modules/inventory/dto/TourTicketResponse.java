package com.nthn.tourflowbackend.modules.inventory.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TourTicketResponse(
    Integer id,
    Integer departureId,
    Integer agencyId,
    String name,
    String priceGroup,
    BigDecimal unitPrice,
    Integer quantity,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
