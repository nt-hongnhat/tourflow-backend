package com.nthn.tourflowbackend.modules.location.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PlaceCreateRequest(
    @NotNull @Positive Integer districtId,
    @NotBlank @Size(max = 255) String name,
    @Size(max = 255) String address,
    String description) {}
