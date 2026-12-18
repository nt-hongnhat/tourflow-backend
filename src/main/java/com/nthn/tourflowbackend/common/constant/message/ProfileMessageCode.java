package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code profile} domain. Prefix: {@code
 * PRF}.
 *
 * <p>All codes correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum ProfileMessageCode implements LocalizedMessageCode {
  AGENCY_INACTIVE("PRF400", HttpStatus.BAD_REQUEST),
  AGENCY_NOT_FOUND("PRF424", HttpStatus.NOT_FOUND),
  CUSTOMER_NOT_FOUND("PRF404", HttpStatus.NOT_FOUND),
  DUPLICATE_ACCOUNT_PROFILE("PRF429", HttpStatus.CONFLICT),
  DUPLICATE_ID_CARD("PRF410", HttpStatus.CONFLICT),
  DUPLICATE_PHONE("PRF409", HttpStatus.CONFLICT),
  EMPLOYEE_ALREADY_ASSIGNED("PRF419", HttpStatus.CONFLICT),
  EMPLOYEE_NOT_FOUND("PRF414", HttpStatus.NOT_FOUND);

  private final String code;
  private final HttpStatus httpStatus;
}
