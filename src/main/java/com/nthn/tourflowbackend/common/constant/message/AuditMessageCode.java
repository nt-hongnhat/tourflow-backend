package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code audit} domain. Prefix: {@code
 * AUM}.
 *
 * <p>All codes correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum AuditMessageCode implements LocalizedMessageCode {
  ANNOTATED_FIELD_SET_FAILED("AUM001"),
  SETTER_INVOCATION_FAILED("AUM003"),
  SETTER_NOT_FOUND("AUM002");

  private final String code;
  private final HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
}
