package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;

/**
 * Thrown when an authenticated caller is not allowed to perform an operation at
 * the application or ownership level (defaults to {@link HttpStatus#FORBIDDEN
 * 403}).
 *
 * <p><strong>When to use:</strong>
 *
 * <ul>
 *   <li>Object-level / IDOR checks (e.g., modifying another customer's booking,
 *       agency-scoped resource, or comment/feedback not owned by the caller).
 *   <li>Domain RBAC/policy checks outside Spring Security method interceptors.
 * </ul>
 *
 * <p><strong>When NOT to use:</strong> Missing or invalid credentials should
 * use {@link UnauthorizedException} or Spring Security's authentication entry
 * point.
 */
public class ForbiddenOperationException extends BusinessException {

  /**
   * @param messageCode forbidden message code (e.g. {@code
   *     ContentMessageCode.NOT_CONTENT_OWNER})
   * @param args optional message arguments
   */
  public ForbiddenOperationException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.FORBIDDEN, args);
  }

  /**
   * Creates a forbidden-operation exception with the specified localized
   * message code and explicit HTTP status.
   *
   * @param messageCode localized message code describing the forbidden
   *     operation; must not be {@code null}
   * @param httpStatus HTTP status to return to the client
   * @param args optional arguments interpolated into the localized message
   */
  public ForbiddenOperationException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, httpStatus, args);
  }

  /**
   * Creates a forbidden-operation exception with the specified localized
   * message code, underlying cause, and explicit HTTP status.
   *
   * @param messageCode localized message code describing the forbidden
   *     operation; must not be {@code null}
   * @param cause the underlying cause of the exception
   * @param args optional arguments interpolated into the localized message
   */
  public ForbiddenOperationException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
  }
}
