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
  DEPARTURE_IN_USE("INV420", HttpStatus.CONFLICT),
  DEPARTURE_NOT_FOUND("INV404", HttpStatus.NOT_FOUND),
  DEPARTURE_CAPACITY_BELOW_BOOKED("INV441", HttpStatus.CONFLICT),
  DEPARTURE_NOT_OPEN("INV400", HttpStatus.BAD_REQUEST),
  DUPLICATE_SURCHARGE_NAME("INV429", HttpStatus.CONFLICT),
  INSUFFICIENT_SLOTS("INV409", HttpStatus.CONFLICT),
  INSUFFICIENT_TICKETS("INV419", HttpStatus.CONFLICT),
  SURCHARGE_IN_USE("INV425", HttpStatus.CONFLICT),
  SURCHARGE_NOT_FOUND("INV424", HttpStatus.NOT_FOUND),
  TICKET_IN_USE("INV421", HttpStatus.CONFLICT),
  TICKET_NOT_FOUND("INV414", HttpStatus.NOT_FOUND),
  TICKET_QUANTITY_BELOW_BOOKED("INV440", HttpStatus.CONFLICT),
  TICKET_SURCHARGE_CONFLICT("INV439", HttpStatus.CONFLICT),
  TICKET_SURCHARGE_NOT_FOUND("INV434", HttpStatus.NOT_FOUND);

  private final String code;
  private final HttpStatus httpStatus;
}
