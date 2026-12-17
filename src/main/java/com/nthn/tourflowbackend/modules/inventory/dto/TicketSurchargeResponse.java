package com.nthn.tourflowbackend.modules.inventory.dto;

import java.time.LocalDateTime;

public record TicketSurchargeResponse(
    Integer tourTicketId,
    Integer surchargeId,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
