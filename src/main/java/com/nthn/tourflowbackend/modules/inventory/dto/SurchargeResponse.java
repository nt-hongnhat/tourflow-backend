package com.nthn.tourflowbackend.modules.inventory.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SurchargeResponse(
    Integer id,
    String name,
    BigDecimal value,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
