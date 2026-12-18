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
   * @param messageCode inventory shortage message code
   * @param args optional message arguments (e.g. requested vs. available
   *     quantity)
   */
  public InsufficientInventoryException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.CONFLICT, args);
  }
}
