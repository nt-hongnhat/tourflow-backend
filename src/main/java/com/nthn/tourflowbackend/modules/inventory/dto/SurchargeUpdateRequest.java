package com.nthn.tourflowbackend.modules.inventory.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record SurchargeUpdateRequest(
    @NotBlank @Size(max = 100) String name,
    @NotNull @DecimalMin("0.00") @Digits(integer = 16, fraction = 2)
        BigDecimal value) {}
