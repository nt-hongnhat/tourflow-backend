package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;

/**
 * Thrown on uniqueness collisions, duplicate submissions, or resource conflicts
 * (defaults to {@link HttpStatus#CONFLICT 409}).
 *
 * <p><strong>When to use:</strong>
 *
 * <ul>
 *   <li>Duplicate natural/business keys detected before flush (e.g., email,
 *       phone, ID card, slug, employee already assigned to an agency).
 *   <li>Idempotency or concurrency collisions where a conflicting record
 *       already exists.
 * </ul>
 *
 * <p><strong>When NOT to use:</strong> For seat/ticket quota exhaustion on a
 * departure, prefer {@link InsufficientInventoryException}; for
 * lifecycle/workflow rules, prefer {@link InvalidStateException}.
 */
public class ConflictException extends BusinessException {

  /**
   * @param messageCode conflict message code
   * @param args optional message arguments
   */
  public ConflictException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.CONFLICT, args);
  }

  /**
   * @param messageCode conflict message code
   * @param httpStatus override HTTP status when a non-409 conflict response is
   *     required
   * @param args optional message arguments
   */
  public ConflictException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, httpStatus, args);
  }
}
