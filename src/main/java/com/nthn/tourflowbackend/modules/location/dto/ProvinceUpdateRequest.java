package com.nthn.tourflowbackend.modules.location.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProvinceUpdateRequest(@NotBlank @Size(max = 100) String name) {}
