package com.nthn.tourflowbackend.modules.iam.dto;

import java.util.Set;

public record MeResponse(
    Integer id,
    String username,
    String email,
    String avatarUrl,
    Set<String> roles,
    Set<String> permissions) {}
