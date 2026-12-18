package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;

/**
 * Thrown when a requested entity, aggregate, or sub-resource cannot be found
 * (defaults to {@link HttpStatus#NOT_FOUND 404}).
 *
 * <p><strong>When to use:</strong>
 *
 * <ul>
 *   <li>Lookup by ID, slug, or unique code returns empty (including records
 *       hidden by soft delete or tenant scoping).
 *   <li>Referenced parent/child resources in a command do not exist (e.g.,
 *       {@code TUR424}, {@code PRF424}, {@code CNT404}).
 * </ul>
 *
 * <p><strong>When NOT to use:</strong> Do not use for permission failures on an
 * existing record (use {@link ForbiddenOperationException}) or invalid state
 * transitions.
 */
public class ResourceNotFoundException extends BusinessException {

  /**
   * @param messageCode domain not-found code (e.g. {@code
   *     TourMessageCode.TOUR_NOT_FOUND})
   * @param args optional message arguments (e.g. identifier)
   */
  public ResourceNotFoundException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.NOT_FOUND, args);
  }
}
