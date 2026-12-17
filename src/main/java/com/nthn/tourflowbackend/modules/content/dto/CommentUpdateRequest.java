package com.nthn.tourflowbackend.modules.content.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record CommentUpdateRequest(
    @NotNull @Positive Integer newsId,
    @NotBlank String content,
    @DecimalMin("0.0") @DecimalMax("5.0") @Digits(integer = 1, fraction = 1)
        BigDecimal rating) {}
