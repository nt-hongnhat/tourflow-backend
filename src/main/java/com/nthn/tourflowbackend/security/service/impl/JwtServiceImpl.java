package com.nthn.tourflowbackend.security.service.impl;

import com.nthn.tourflowbackend.security.jwt.JwtProperties;
import com.nthn.tourflowbackend.security.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

@Service
public class JwtServiceImpl implements JwtService {
  private static final String CLAIM_ACCOUNT_ID = "accountId";
  private static final String CLAIM_TYPE = "type";
  private static final String TYPE_ACCESS = "access";
  private static final String TYPE_REFRESH = "refresh";
  private final JwtProperties properties;
  private final SecretKey signingKey;

  public JwtServiceImpl(final JwtProperties properties) {
    this.properties = properties;
    signingKey =
        Keys.hmacShaKeyFor(
            properties.secret().getBytes(StandardCharsets.UTF_8));
  }

  @Override
  public Integer extractAccountId(final String token) {
    return parseClaims(token).get(CLAIM_ACCOUNT_ID, Integer.class);
  }

  @Override
  public String extractUsername(final String token) {
    return parseClaims(token).getSubject();
  }

  @Override
  public String generateAccessToken(
      final Integer accountId, final String username) {
    return buildToken(
        username,
        properties.accessTokenExpirationMs(),
        Map.of(CLAIM_TYPE, TYPE_ACCESS, CLAIM_ACCOUNT_ID, accountId));
  }

  @Override
  public String generateRefreshToken(
      final Integer accountId, final String username) {
    return buildToken(
        username,
        properties.refreshTokenExpirationMs(),
        Map.of(CLAIM_TYPE, TYPE_REFRESH, CLAIM_ACCOUNT_ID, accountId));
  }

  @Override
  public boolean isAccessTokenValid(final String token) {
    return hasType(token, TYPE_ACCESS);
  }

  @Override
  public boolean isRefreshTokenValid(final String token) {
    return hasType(token, TYPE_REFRESH);
  }

  private String buildToken(
      final String subject,
      final long expirationMs,
      final Map<String, Object> extraClaims) {
    final Instant now = Instant.now();
    return Jwts.builder()
        .subject(subject)
        .claims(extraClaims)
        .issuedAt(Date.from(now))
        .expiration(Date.from(now.plusMillis(expirationMs)))
        .signWith(signingKey)
        .compact();
  }

  private boolean hasType(final CharSequence token, final String expectedType) {
    try {
      final Claims claims = parseClaims(token);
      final String type = claims.get(CLAIM_TYPE, String.class);
      return Objects.equals(expectedType, type)
          && claims.getExpiration().after(new Date());
    } catch (final JwtException | IllegalArgumentException ex) {
      return false;
    }
  }

  private Claims parseClaims(final CharSequence token) {
    return Jwts.parser()
        .verifyWith(signingKey)
        .build()
        .parseSignedClaims(token)
        .getPayload();
  }
}
