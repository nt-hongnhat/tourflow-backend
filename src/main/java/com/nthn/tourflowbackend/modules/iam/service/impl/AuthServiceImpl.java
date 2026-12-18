package com.nthn.tourflowbackend.modules.iam.service.impl;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.common.exception.UnauthorizedException;
import com.nthn.tourflowbackend.modules.iam.dto.*;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.entity.AccountRoleEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
import com.nthn.tourflowbackend.modules.iam.model.AccountRoleId;
import com.nthn.tourflowbackend.modules.iam.model.Role;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRoleRepository;
import com.nthn.tourflowbackend.modules.iam.repository.RoleRepository;
import com.nthn.tourflowbackend.modules.iam.service.AuthService;
import com.nthn.tourflowbackend.security.jwt.JwtProperties;
import com.nthn.tourflowbackend.security.service.JwtService;
import com.nthn.tourflowbackend.security.service.impl.CustomUserDetailsService;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Handles IAM authentication flows including registration, credential login,
 * token refresh, and current-principal profile projection.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
  private static final String DEFAULT_CUSTOMER_ROLE = "CUSTOMER";
  private final AccountRepository accountRepository;
  private final AccountRoleRepository accountRoleRepository;
  private final AuthenticationManager authenticationManager;
  private final JwtProperties jwtProperties;
  private final JwtService jwtService;
  private final PasswordEncoder passwordEncoder;
  private final RoleRepository roleRepository;
  private final CustomUserDetailsService userDetailsService;

  @Override
  @Transactional(readOnly = true)
  public MeResponse getMe(final AccountPrincipal principal) {
    if (null == principal) {
      log.warn("Profile lookup rejected because principal is missing");
      throw new UnauthorizedException(IamMessageCode.UNAUTHORIZED);
    }

    final Set<String> roles = new LinkedHashSet<>();
    final Set<String> permissions = new LinkedHashSet<>();

    principal.getAuthorities().stream()
        .map(GrantedAuthority::getAuthority)
        .filter(Objects::nonNull)
        .forEachOrdered(auth -> {
          if (auth.startsWith("ROLE_")) {
            roles.add(auth);
          } else {
            permissions.add(auth);
          }
        });

    log.debug("Loaded profile for Account id={}", principal.accountId());
    return new MeResponse(
        principal.accountId(),
        principal.getUsername(),
        principal.email(),
        null,
        roles,
        permissions);
  }

  @Override
  public TokenResponse login(final @NonNull LoginRequest request) {
    try {
      final Authentication authentication =
          authenticationManager.authenticate(
              new UsernamePasswordAuthenticationToken(
                  request.usernameOrEmail(), request.password()));
      final AccountPrincipal principal =
          (AccountPrincipal) authentication.getPrincipal();
      if (null == principal) {
        throw new UnauthorizedException(IamMessageCode.UNAUTHORIZED);
      }
      log.info("Authenticated Account id={}", principal.accountId());
      return issueTokens(principal.accountId(), principal.getUsername());
    } catch (final DisabledException ex) {
      log.warn("Login rejected for disabled account");
      throw new ForbiddenOperationException(IamMessageCode.FORBIDDEN, ex);
    } catch (final BadCredentialsException ex) {
      log.warn("Login rejected due to invalid credentials");
      throw new UnauthorizedException(IamMessageCode.INVALID_CREDENTIALS, ex);
    }
  }

  @Override
  public TokenResponse refresh(final @NonNull RefreshTokenRequest request) {
    final String token = request.refreshToken();
    if (!jwtService.isRefreshTokenValid(token)) {
      log.warn(
          "Token refresh rejected due to invalid or expired refresh token");
      throw new UnauthorizedException(IamMessageCode.UNAUTHORIZED);
    }

    final String username = jwtService.extractUsername(token);
    final AccountPrincipal principal =
        (AccountPrincipal) userDetailsService.loadUserByUsername(username);

    log.info("Refreshed tokens for Account id={}", principal.accountId());
    return issueTokens(principal.accountId(), principal.getUsername());
  }

  @Override
  public TokenResponse register(final @NonNull RegisterRequest request) {
    if (accountRepository.existsByUsername(request.username())) {
      log.warn("Registration rejected due to duplicate username");
      throw new ConflictException(
          IamMessageCode.DUPLICATE_USERNAME, request.username());
    }
    if (accountRepository.existsByEmail(request.email())) {
      log.warn("Registration rejected due to duplicate email");
      throw new ConflictException(
          IamMessageCode.DUPLICATE_EMAIL, request.email());
    }

    final Role customerRole =
        roleRepository
            .findByCode(DEFAULT_CUSTOMER_ROLE)
            .orElseThrow(() -> {
              log.error(
                  "Default role {} is missing from configuration data",
                  DEFAULT_CUSTOMER_ROLE);
              return new ResourceNotFoundException(
                  IamMessageCode.ACCOUNT_NOT_FOUND, DEFAULT_CUSTOMER_ROLE);
            });

    final Account newAccount =
        new AccountEntity()
            .setUsername(request.username())
            .setEmail(request.email())
            .setPasswordHash(passwordEncoder.encode(request.password()))
            .setAvatarUrl(request.avatarUrl());

    final Account savedAccount = accountRepository.save(newAccount);

    final AccountRole accountRole =
        new AccountRoleEntity()
            .setId(
                new AccountRoleId(savedAccount.getId(), customerRole.getId()))
            .setAccount(savedAccount)
            .setRole(customerRole)
            .setAssignedAt(LocalDateTime.now());
    accountRoleRepository.save(accountRole);

    log.info(
        "Registered Account id={} with default role {}",
        savedAccount.getId(),
        DEFAULT_CUSTOMER_ROLE);
    return issueTokens(savedAccount.getId(), savedAccount.getUsername());
  }

  private @NonNull TokenResponse issueTokens(
      final Integer accountId, final String username) {
    final String accessToken =
        jwtService.generateAccessToken(accountId, username);
    final String refreshToken =
        jwtService.generateRefreshToken(accountId, username);
    return new TokenResponse(
        accessToken,
        refreshToken,
        "Bearer",
        jwtProperties.accessTokenExpirationMs());
  }
}
