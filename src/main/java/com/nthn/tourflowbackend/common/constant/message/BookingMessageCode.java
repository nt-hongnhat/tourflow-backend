package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code booking} domain. Prefix: {@code
 * BKG}.
 *
 * <p>All constants provide a stable localization code and an associated HTTP
 * status for booking-related application responses and exception handling.
 * Codes are expected to correspond to entries in {@code
 * /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum BookingMessageCode implements LocalizedMessageCode {
  BOOKING_NOT_FOUND("BKG404", HttpStatus.NOT_FOUND),
  EMPTY_ITEMS("BKG400", HttpStatus.BAD_REQUEST),
  INVALID_STATUS_TRANSITION("BKG409", HttpStatus.CONFLICT);

  private final String code;
  private final HttpStatus httpStatus;
}
