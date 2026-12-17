package com.nthn.tourflowbackend.modules.content.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CommentResponse(
    Integer id,
    Integer accountId,
    Integer newsId,
    String content,
    BigDecimal rating,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
