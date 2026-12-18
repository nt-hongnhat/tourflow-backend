package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import lombok.Getter;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;

/**
 * Base runtime exception for domain and business-rule violations in {@code
 * VoyaCore}.
 *
 * <p>Carries a {@link LocalizedMessageCode} for i18n resolution, optional
 * format arguments, and an explicit {@link HttpStatus} mapped by {@code
 * GlobalExceptionHandler}.
 *
 * <p><strong>When to use:</strong>
 *
 * <ul>
 *   <li>Prefer a more specific subclass ({@link ResourceNotFoundException},
 *       {@link ConflictException}, {@link ForbiddenOperationException}, {@link
 *       UnauthorizedException}, {@link InvalidStateException}, {@link
 *       InsufficientInventoryException}) when the semantics fit.
 *   <li>Use {@code BusinessException} directly for ad-hoc domain rules that do
 *       not match an existing subclass or need a custom HTTP status.
 * </ul>
 */
@Getter
public class BusinessException extends ApplicationException {

  private final HttpStatus httpStatus;

  /**
   * Creates a business exception with an explicit HTTP status.
   *
   * @param messageCode i18n message key metadata (must not be {@code null})
   * @param httpStatus HTTP status to return to the client
   * @param args optional arguments interpolated into the localized message
   */
  BusinessException(
      final @NonNull LocalizedMessageCode messageCode,
      final HttpStatus httpStatus,
      final Object... args) {
    super(messageCode, args);
    this.httpStatus = httpStatus;
  }

  /**
   * Creates a business exception using the default HTTP status defined by
   * {@code messageCode}.
   *
   * @param messageCode i18n message key metadata (must not be {@code null})
   * @param args optional arguments interpolated into the localized message
   */
  public BusinessException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    this(messageCode, messageCode.getHttpStatus(), args);
  }

  /**
   * Creates a business exception with an explicit HTTP status.
   *
   * @param messageCode i18n message key metadata (must not be {@code null})
   * @param cause the underlying cause of the exception
   * @param args optional arguments interpolated into the localized message
   */
  BusinessException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(messageCode, cause, args);
    httpStatus = messageCode.getHttpStatus();
  }
}
