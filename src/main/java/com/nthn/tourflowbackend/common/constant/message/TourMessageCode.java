package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code tour} domain. Prefix: {@code TUR}.
 *
 * <p>All codes correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum TourMessageCode implements LocalizedMessageCode {
  CATEGORY_NOT_FOUND("TUR404", HttpStatus.NOT_FOUND),
  DUPLICATE_SLUG("TUR409", HttpStatus.CONFLICT),
  INVALID_DURATION("TUR400", HttpStatus.BAD_REQUEST),
  SCHEDULE_NOT_FOUND("TUR434", HttpStatus.NOT_FOUND),
  TOUR_GROUP_NOT_FOUND("TUR414", HttpStatus.NOT_FOUND),
  TOUR_IMAGE_NOT_FOUND("TUR444", HttpStatus.NOT_FOUND),
  TOUR_INACTIVE("TUR401", HttpStatus.BAD_REQUEST),
  TOUR_NOT_FOUND("TUR424", HttpStatus.NOT_FOUND);

  private final String code;
  private final HttpStatus httpStatus;
}
