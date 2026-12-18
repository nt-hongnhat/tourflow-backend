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
   * Creates a resource-not-found exception with an explicit HTTP status.
   *
   * @param messageCode localized not-found message code metadata; must not be
   *     {@code null}
   * @param httpStatus HTTP status to return to the client
   * @param args optional arguments interpolated into the localized message
   */
  public ResourceNotFoundException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, httpStatus, args);
  }

  /**
   * Creates a resource-not-found exception with the HTTP status defined by the
   * localized message code and an underlying cause.
   *
   * @param messageCode localized not-found message code metadata; must not be
   *     {@code null}
   * @param cause the underlying cause of the exception
   * @param args optional arguments interpolated into the localized message
   */
  public ResourceNotFoundException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
  }

  /**
   * Creates a resource-not-found exception with HTTP 404 Not Found status.
   *
   * @param messageCode localized not-found message code metadata; must not be
   *     {@code null}
   * @param args optional arguments interpolated into the localized message
   */
  public ResourceNotFoundException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.NOT_FOUND, args);
  }
}
