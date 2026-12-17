package com.nthn.tourflowbackend.modules.profile.dto;

import java.time.LocalDateTime;

public record CustomerResponse(
    Integer id,
    Integer accountId,
    String fullName,
    String gender,
    String idCard,
    String nationality,
    String phone,
    String address,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime lastModifiedAt) {}
