package com.nthn.tourflowbackend.modules.profile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record EmployeeUpdateRequest(
    @NotNull @Positive Integer accountId,
    @NotBlank @Size(max = 100) String fullName,
    @Size(max = 10) String gender,
    @Size(max = 20) String idCard,
    LocalDate birthDate,
    @Size(max = 20) String phone,
    @Size(max = 255) String address,
    @NotNull Boolean active) {}
