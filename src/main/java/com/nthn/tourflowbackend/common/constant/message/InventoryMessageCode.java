package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code inventory} domain. Prefix: {@code
 * INV}.
 *
 * <p>All codes correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum InventoryMessageCode implements LocalizedMessageCode {
  DEPARTURE_NOT_FOUND("INV404", HttpStatus.NOT_FOUND),
  DEPARTURE_NOT_OPEN("INV400", HttpStatus.BAD_REQUEST),
  INSUFFICIENT_SLOTS("INV409", HttpStatus.CONFLICT),
  INSUFFICIENT_TICKETS("INV419", HttpStatus.CONFLICT),
  TICKET_NOT_FOUND("INV414", HttpStatus.NOT_FOUND);

  private final String code;
  private final HttpStatus httpStatus;
}
