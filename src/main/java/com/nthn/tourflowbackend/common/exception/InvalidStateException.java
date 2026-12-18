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
   * @param messageCode invalid-state message code
   * @param httpStatus override HTTP status (e.g. {@link HttpStatus#BAD_REQUEST
   *     400}) when needed
   * @param args optional message arguments
   */
  public InvalidStateException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, httpStatus, args);
  }
}
