package com.nthn.tourflowbackend.modules.inventory.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record TourTicketUpdateRequest(
    @NotNull @Positive Integer departureId,
    @NotNull @Positive Integer agencyId,
    @NotBlank @Size(max = 255) String name,
    @Size(max = 100) String priceGroup,
    @NotNull @DecimalMin("0.00") @Digits(integer = 16, fraction = 2)
        BigDecimal unitPrice,
    @NotNull @Min(0) Integer quantity) {}
