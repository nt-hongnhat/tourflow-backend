package com.nthn.tourflowbackend.modules.profile.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AgencyEmployeeResponse(
    Integer agencyId,
    Integer employeeId,
    LocalDate hireDate,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
