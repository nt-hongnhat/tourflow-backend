package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;

/**
 * Thrown when an operation is invalid for the current lifecycle state of an
 * aggregate or input parameters (defaults to {@link
 * HttpStatus#UNPROCESSABLE_ENTITY 422}).
 *
 * <p><strong>When to use:</strong>
 *
 * <ul>
 *   <li>Illegal state transitions (e.g., cancelling an already completed
 *       booking, editing a closed departure, activating an inactive tour or
 *       agency).
 *   <li>Cross-field or domain-invariant failures that pass basic Bean
 *       Validation.
 * </ul>
 *
 * <p><strong>When NOT to use:</strong> For ticket/seat allocation shortages,
 * prefer {@link InsufficientInventoryException}.
 */
public class InvalidStateException extends BusinessException {

  /**
   * @param messageCode invalid-state message code
   * @param args optional message arguments
   */
  public InvalidStateException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.UNPROCESSABLE_CONTENT, args);
  }

  /**
   * Creates an invalid-state exception with an explicit cause and HTTP status.
   *
   * @param messageCode invalid-state message code used for localization
   * @param cause the underlying cause of the exception
   * @param args optional arguments interpolated into the localized message
   */
  public InvalidStateException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
  }

  /**
   * Creates an invalid-state exception with an explicit HTTP status.
   *
   * @param messageCode invalid-state message code used for localization
   * @param httpStatus HTTP status to return to the client
   * @param args optional arguments interpolated into the localized message
   */
  public InvalidStateException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, httpStatus, args);
  }
}
