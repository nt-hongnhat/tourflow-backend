package com.nthn.tourflowbackend.common.constant.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * i18n message-code constants for the {@code content} domain. Prefix: {@code
 * CNT}.
 *
 * <p>All codes correspond to entries in {@code /i18n/messages*.properties}.
 */
@Getter
@RequiredArgsConstructor
public enum ContentMessageCode implements LocalizedMessageCode {
  COMMENT_NOT_FOUND("CNT424", HttpStatus.NOT_FOUND),
  FEEDBACK_NOT_FOUND("CNT434", HttpStatus.NOT_FOUND),
  INVALID_RATING("CNT400", HttpStatus.BAD_REQUEST),
  NEWS_HAS_ACTIVE_CONTENT("CNT410", HttpStatus.CONFLICT),
  NEWS_IMAGE_NOT_FOUND("CNT414", HttpStatus.NOT_FOUND),
  NEWS_INACTIVE("CNT409", HttpStatus.BAD_REQUEST),
  NEWS_NOT_FOUND("CNT404", HttpStatus.NOT_FOUND),
  NOT_CONTENT_OWNER("CNT403", HttpStatus.FORBIDDEN);

  private final String code;
  private final HttpStatus httpStatus;
}
