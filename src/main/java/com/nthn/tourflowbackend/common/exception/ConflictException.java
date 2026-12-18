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
   * Creates a conflict exception with HTTP 409 Conflict status.
   *
   * @param messageCode localized message code used for error resolution; must
   *     not be {@code null}
   * @param args optional arguments interpolated into the localized message
   */
  public ConflictException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.CONFLICT, args);
  }

  /**
   * Creates a conflict exception with an underlying cause and an explicit HTTP
   * status.
   *
   * @param messageCode conflict message code used for localized error
   *     resolution; must not be {@code null}
   * @param cause underlying cause of the conflict exception
   * @param args optional arguments interpolated into the localized message
   */
  public ConflictException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
  }
}
