package com.nthn.tourflowbackend.modules.profile.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmployeeResponse(
    Integer id,
    Integer accountId,
    String fullName,
    String gender,
    String idCard,
    LocalDate birthDate,
    String phone,
    String address,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
