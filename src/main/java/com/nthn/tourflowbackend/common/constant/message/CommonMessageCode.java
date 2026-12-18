package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code common} domain. Prefix: {@code
 * SYS}.
 *
 * <p>All codes correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum CommonMessageCode implements LocalizedMessageCode {
  INTERNAL_SERVER_ERROR("SYS500", HttpStatus.INTERNAL_SERVER_ERROR),
  INVALID_REQUEST("SYS400", HttpStatus.BAD_REQUEST),
  OPTIMISTIC_LOCK_CONFLICT("SYS410", HttpStatus.CONFLICT),
  RESOURCE_CONFLICT("SYS409", HttpStatus.CONFLICT),
  RESOURCE_NOT_FOUND("SYS404", HttpStatus.NOT_FOUND),
  SUCCESS("SYS000", HttpStatus.OK),
  VALIDATION_FAILED("SYS401", HttpStatus.BAD_REQUEST);

  private final String code;
  private final HttpStatus httpStatus;
}
