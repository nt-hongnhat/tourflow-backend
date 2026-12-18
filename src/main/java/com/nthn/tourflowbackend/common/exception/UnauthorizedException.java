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
   * @param messageCode unauthorized message code
   * @param args optional message arguments
   */
  public UnauthorizedException(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    super(messageCode, HttpStatus.UNAUTHORIZED, args);
  }
}
