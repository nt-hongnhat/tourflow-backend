package com.nthn.tourflowbackend.modules.profile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AgencyUpdateRequest(
    @NotBlank @Size(max = 100) String name,
    @Size(max = 20) String phone,
    @Size(max = 255) String address,
    @NotNull Boolean active) {}
