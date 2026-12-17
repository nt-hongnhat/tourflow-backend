package com.nthn.tourflowbackend.modules.profile.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record AgencyEmployeeUpdateRequest(
    @NotNull @Positive Integer agencyId,
    @NotNull @Positive Integer employeeId,
    @NotNull LocalDate hireDate) {}
