package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;

/**
 * Thrown when a request lacks valid authentication context in
 * application/service code (defaults to {@link HttpStatus#UNAUTHORIZED 401}).
 *
 * <p><strong>When to use:</strong>
 *
 * <ul>
 *   <li>Missing principal/account mapping when resolving the current user
 *       inside a service.
 *   <li>Token/session validation failures raised outside the servlet security
 *       filter chain.
 * </ul>
 *
 * <p><strong>When NOT to use:</strong> When the user is authenticated but lacks
 * rights for the target resource, use {@link ForbiddenOperationException}.
 */
public class UnauthorizedException extends BusinessException {

  /**
   * Creates an unauthorized exception with an explicit HTTP status and
   * localized message arguments.
   *
   * @param messageCode localized message code used for error resolution; must
   *     not be {@code null}
   * @param httpStatus HTTP status to return to the client
   * @param args optional arguments interpolated into the localized message
   */
  public UnauthorizedException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, httpStatus, args);
  }

  /**
   * Creates an unauthorized exception with an underlying cause and localized
   * message arguments.
   *
   * @param messageCode localized message code used for error resolution; must
   *     not be {@code null}
   * @param cause underlying cause of the exception; may be {@code null}
   * @param args optional arguments interpolated into the localized message
   */
  public UnauthorizedException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
  }

  /**
   * Creates an unauthorized exception with HTTP 401 Unauthorized status.
   *
   * @param messageCode localized message code used for error resolution; must
   *     not be {@code null}
   * @param args optional arguments interpolated into the localized message
   */
  public UnauthorizedException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.UNAUTHORIZED, args);
  }
}
