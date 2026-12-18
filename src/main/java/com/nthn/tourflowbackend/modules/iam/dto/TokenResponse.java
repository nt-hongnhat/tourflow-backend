package com.nthn.tourflowbackend.modules.iam.dto;

public record TokenResponse(
    String accessToken,
    String refreshToken,
    String tokenType,
    long accessTokenExpiresInMs) {}
