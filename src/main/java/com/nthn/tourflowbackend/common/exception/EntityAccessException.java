package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception to indicate errors that occur while accessing or modifying
 * entity fields. This exception is typically thrown when there are issues with
 * reflection or property access during entity manipulation.
 */
@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class EntityAccessException extends ApplicationException {

  /**
   * Constructs a new {@code EntityAccessException} with the specified message
   * code and arguments.
   *
   * @param messageCode the i18n message code identifying the error; must not be
   *     {@code null}
   * @param args optional arguments substituted into the localized message; may
   *     be empty
   */
  public EntityAccessException(
      final LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, args);
  }

  /**
   * Constructs a new {@code EntityAccessException} with the specified message
   * code, cause, and arguments.
   *
   * @param messageCode the i18n message code identifying the error; must not be
   *     {@code null}
   * @param cause the cause of the exception; may be {@code null} if nonexistent
   *     or unknown
   * @param args optional arguments substituted into the localized message; may
   *     be empty
   */
  public EntityAccessException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
  }
}
