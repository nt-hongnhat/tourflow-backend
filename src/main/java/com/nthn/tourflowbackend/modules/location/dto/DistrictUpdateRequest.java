package com.nthn.tourflowbackend.modules.location.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DistrictUpdateRequest(
    @NotNull @Positive Integer provinceId,
    @NotBlank @Size(max = 100) String name) {}
