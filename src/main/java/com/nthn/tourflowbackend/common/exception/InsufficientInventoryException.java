package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;

/**
 * Thrown when requested tour tickets, seats, or agency allocations exceed
 * available inventory (defaults to {@link HttpStatus#CONFLICT 409}).
 *
 * <p><strong>When to use:</strong>
 *
 * <ul>
 *   <li>Booking or cart checkout requests more tickets than remaining capacity
 *       on a {@code tour_departure}.
 *   <li>Agency quota allocation or reservation fails due to insufficient
 *       remaining stock.
 * </ul>
 *
 * <p><strong>When NOT to use:</strong> For general duplicate keys or
 * non-inventory state errors, use {@link ConflictException} or {@link
 * InvalidStateException}.
 */
public class InsufficientInventoryException extends BusinessException {

  /**
   * Creates an insufficient-inventory exception with an explicit HTTP status.
   *
   * @param messageCode localized inventory shortage message code; must not be
   *     {@code null}
   * @param httpStatus HTTP status to return to the client
   * @param args optional arguments interpolated into the localized message
   */
  public InsufficientInventoryException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, httpStatus, args);
  }

  /**
   * Creates an insufficient-inventory exception with an underlying cause and an
   * explicit HTTP status.
   *
   * @param messageCode localized inventory shortage message code; must not be
   *     {@code null}
   * @param cause the underlying cause of the exception
   * @param args optional arguments interpolated into the localized message
   */
  public InsufficientInventoryException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
  }

  /**
   * Creates an insufficient-inventory exception using {@link
   * HttpStatus#CONFLICT} as the HTTP status returned to the client.
   *
   * @param messageCode localized inventory shortage message code; must not be
   *     {@code null}
   * @param args optional arguments interpolated into the localized message
   */
  public InsufficientInventoryException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.CONFLICT, args);
  }
}
