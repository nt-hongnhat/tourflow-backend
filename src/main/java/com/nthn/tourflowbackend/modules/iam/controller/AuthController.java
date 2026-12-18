package com.nthn.tourflowbackend.modules.iam.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.iam.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

/**
 * Exposes IAM authentication endpoints for registration, login, token refresh,
 * and current-principal inspection.
 */
public interface AuthController {
  /**
   * Authenticates credentials and issues access and refresh tokens.
   *
   * @param request validated login payload
   * @return HTTP 200 response containing access and refresh tokens
   */
  TokenResponse login(@Valid LoginRequest request);

  /**
   * Returns profile information, roles, and permissions for the authenticated
   * account.
   *
   * @param principal authenticated security principal
   * @return HTTP 200 response containing account profile details
   */
  MeResponse me(AccountPrincipal principal);

  /**
   * Exchanges a valid refresh token for a new token pair.
   *
   * @param request validated refresh token payload
   * @return HTTP 200 response containing refreshed tokens
   */
  TokenResponse refresh(@Valid RefreshTokenRequest request);

  /**
   * Registers a new account and returns an initial JWT token pair.
   *
   * @param request validated registration payload
   * @return HTTP 201 response containing access and refresh tokens
   */
  ResponseEntity<TokenResponse> register(@Valid RegisterRequest request);
}
