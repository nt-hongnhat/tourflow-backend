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
  CATEGORY_IN_USE("TUR449", HttpStatus.CONFLICT),
  CATEGORY_NOT_FOUND("TUR404", HttpStatus.NOT_FOUND),
  DESTINATION_KEY_IMMUTABLE("TUR468", HttpStatus.UNPROCESSABLE_CONTENT),
  DUPLICATE_DESTINATION_ORDER("TUR465", HttpStatus.CONFLICT),
  DUPLICATE_IMAGE_ORDER("TUR467", HttpStatus.CONFLICT),
  DUPLICATE_SCHEDULE_DAY("TUR466", HttpStatus.CONFLICT),
  DUPLICATE_SLUG("TUR409", HttpStatus.CONFLICT),
  INVALID_DURATION("TUR400", HttpStatus.BAD_REQUEST),
  SCHEDULE_NOT_FOUND("TUR434", HttpStatus.NOT_FOUND),
  TOUR_DESTINATION_CONFLICT("TUR464", HttpStatus.CONFLICT),
  TOUR_DESTINATION_NOT_FOUND("TUR454", HttpStatus.NOT_FOUND),
  TOUR_GROUP_IN_USE("TUR459", HttpStatus.CONFLICT),
  TOUR_GROUP_NOT_FOUND("TUR414", HttpStatus.NOT_FOUND),
  TOUR_IMAGE_NOT_FOUND("TUR444", HttpStatus.NOT_FOUND),
  TOUR_INACTIVE("TUR401", HttpStatus.BAD_REQUEST),
  TOUR_IN_USE("TUR460", HttpStatus.CONFLICT),
  TOUR_NOT_FOUND("TUR424", HttpStatus.NOT_FOUND);

  private final String code;
  private final HttpStatus httpStatus;
}
