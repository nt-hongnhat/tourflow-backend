package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code iam} domain. Prefix: {@code IAM}.
 *
 * <p>All constants provide a stable localization code and an associated HTTP
 * status for IAM-related application responses and exception handling. Codes
 * are expected to correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum IamMessageCode implements LocalizedMessageCode {
  ACCOUNT_NOT_FOUND("IAM404", HttpStatus.NOT_FOUND),
  DUPLICATE_EMAIL("IAM410", HttpStatus.CONFLICT),
  DUPLICATE_USERNAME("IAM409", HttpStatus.CONFLICT),
  FORBIDDEN("IAM403", HttpStatus.FORBIDDEN),
  INVALID_CREDENTIALS("IAM411", HttpStatus.UNAUTHORIZED),
  UNAUTHORIZED("IAM401", HttpStatus.UNAUTHORIZED);

  private final String code;
  private final HttpStatus httpStatus;
}
