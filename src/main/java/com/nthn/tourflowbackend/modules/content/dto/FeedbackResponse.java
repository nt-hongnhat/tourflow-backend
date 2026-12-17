package com.nthn.tourflowbackend.modules.content.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record FeedbackResponse(
    Integer id,
    Integer accountId,
    Integer tourId,
    String content,
    BigDecimal rating,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
