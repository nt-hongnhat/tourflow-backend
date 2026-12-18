package com.nthn.tourflowbackend.modules.iam.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.iam.controller.AuthController;
import com.nthn.tourflowbackend.modules.iam.dto.*;
import com.nthn.tourflowbackend.modules.iam.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

/**
 * Version 1 REST endpoints for account authentication and current-user
 * inspection, delegated to {@link AuthService}.
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthControllerV1 implements AuthController {

  private final AuthService authService;

  @PostMapping("/login")
  @Override
  public TokenResponse login(@Valid @RequestBody final LoginRequest request) {
    log.debug("Handling authentication action={}", "login");
    return authService.login(request);
  }

  @GetMapping("/me")
  @Override
  public MeResponse me(
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug(
        "Loading current-user profile for account id={}",
        principal.accountId());
    return authService.getMe(principal);
  }

  @PostMapping("/refresh")
  @Override
  public TokenResponse refresh(
      @Valid @RequestBody final RefreshTokenRequest request) {
    log.debug("Handling authentication action={}", "refresh");
    return authService.refresh(request);
  }

  @PostMapping("/register")
  @Override
  public ResponseEntity<TokenResponse> register(
      @Valid @RequestBody final RegisterRequest request) {
    log.debug("Handling authentication action={}", "register");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(authService.register(request));
  }
}
