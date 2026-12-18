package com.nthn.tourflowbackend.security.service;

/**
 * Provides JSON Web Token operations for account authentication and session
 * management.
 *
 * <p>Creates signed access and refresh tokens containing account identity
 * information, extracts identity claims from existing tokens, and validates
 * token type and expiration state.
 */
public interface JwtService {
  /**
   * Extracts the account identifier claim from the specified JSON Web Token.
   *
   * @param token the JSON Web Token from which to extract the account
   *     identifier
   * @return the account identifier contained in the token
   */
  Integer extractAccountId(String token);

  /**
   * Extracts the username claim from the specified JSON Web Token.
   *
   * @param token the JSON Web Token from which to extract the username
   * @return the username contained in the token
   */
  String extractUsername(String token);

  /**
   * Generates a signed access token containing the specified account identity.
   *
   * @param accountId the account identifier to include in the access token
   * @param username the username to include in the access token
   * @return the generated access token
   */
  String generateAccessToken(Integer accountId, String username);

  /**
   * Generates a signed refresh token containing the specified account identity.
   *
   * @param accountId the account identifier to include in the refresh token
   * @param username the username to include in the refresh token
   * @return the generated refresh token
   */
  String generateRefreshToken(Integer accountId, String username);

  /**
   * Determines whether the specified JSON Web Token is a valid access token.
   *
   * @param token the JSON Web Token to validate
   * @return true if the token is a valid, unexpired access token; false
   *     otherwise
   */
  boolean isAccessTokenValid(String token);

  /**
   * Determines whether the specified JSON Web Token is a valid refresh token.
   *
   * @param token the JSON Web Token to validate
   * @return true if the token is a valid, unexpired refresh token; false
   *     otherwise
   */
  boolean isRefreshTokenValid(String token);
}
