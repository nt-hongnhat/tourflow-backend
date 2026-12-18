package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code location} domain. Prefix: {@code
 * LOC}.
 *
 * <p>All codes correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum LocationMessageCode implements LocalizedMessageCode {
  DISTRICT_IN_USE("LOC439", HttpStatus.CONFLICT),
  DISTRICT_NOT_FOUND("LOC414", HttpStatus.NOT_FOUND),
  DUPLICATE_DISTRICT_NAME("LOC419", HttpStatus.CONFLICT),
  DUPLICATE_PROVINCE_NAME("LOC409", HttpStatus.CONFLICT),
  PLACE_IMAGE_NOT_FOUND("LOC434", HttpStatus.NOT_FOUND),
  PLACE_IN_USE("LOC429", HttpStatus.CONFLICT),
  PLACE_NOT_FOUND("LOC424", HttpStatus.NOT_FOUND),
  PROVINCE_IN_USE("LOC449", HttpStatus.CONFLICT),
  PROVINCE_NOT_FOUND("LOC404", HttpStatus.NOT_FOUND);

  private final String code;
  private final HttpStatus httpStatus;
}
