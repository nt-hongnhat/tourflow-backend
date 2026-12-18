package com.nthn.tourflowbackend.modules.iam.service;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.iam.dto.*;

/**
 * Defines authentication and account identity operations for the IAM module.
 *
 * <p>Provides methods for retrieving the authenticated account profile, issuing
 * tokens from login credentials, refreshing tokens with a valid refresh token,
 * and registering a new account.
 *
 * <p>Implementations are responsible for validating request data, verifying
 * credentials and refresh tokens, creating account records during registration,
 * and returning account identity or token responses for the requested
 * operation.
 *
 * @see AccountPrincipal
 * @see MeResponse
 * @see TokenResponse
 * @see LoginRequest
 * @see RefreshTokenRequest
 * @see RegisterRequest
 */
public interface AuthService {

  /**
   * Builds the profile response for the currently authenticated principal,
   * separating {@code ROLE_} authorities from fine-grained permission codes.
   *
   * @param principal authenticated security principal
   * @return current account details, roles, and permissions
   * @throws com.nthn.tourflowbackend.common.exception.UnauthorizedException if
   *     no authenticated principal is present
   */
  MeResponse getMe(AccountPrincipal principal);

  /**
   * Authenticates a user by username or email and returns a fresh token pair.
   *
   * @param request login credentials
   * @return issued access and refresh tokens
   * @throws com.nthn.tourflowbackend.common.exception.UnauthorizedException if
   *     credentials are invalid
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the account is disabled
   */
  TokenResponse login(LoginRequest request);

  /**
   * Validates a refresh token, reloads the latest RBAC authorities, and issues
   * a new token pair.
   *
   * @param request refresh token payload
   * @return newly issued access and refresh tokens
   * @throws com.nthn.tourflowbackend.common.exception.UnauthorizedException if
   *     the refresh token is missing, malformed, or expired
   */
  TokenResponse refresh(RefreshTokenRequest request);

  /**
   * Registers a new account with the default {@code CUSTOMER} role and issues
   * an initial token pair.
   *
   * @param request registration payload containing credentials and optional
   *     avatar URL
   * @return newly issued access and refresh tokens
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     username or email is already in use
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the default customer role is missing
   */
  TokenResponse register(RegisterRequest request);
}
