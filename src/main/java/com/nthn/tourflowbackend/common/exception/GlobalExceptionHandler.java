package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.CommonMessageCode;
import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.i18n.MessageTranslator;
import com.nthn.tourflowbackend.common.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Centralized REST exception handler for the application.
 *
 * <p>Converts security, validation, persistence, business, request parsing, and
 * unexpected exceptions into consistent {@code ApiResponse} error responses.
 * Each response includes an application error code, a translated user-facing
 * message, and the request path where the error occurred.
 *
 * <p>Handles framework-level exceptions by extending {@code
 * ResponseEntityExceptionHandler}, including validation failures from request
 * body binding and unreadable HTTP messages.
 *
 * <p>Logs handled exceptions at an appropriate level while avoiding exposure of
 * internal exception details in client responses.
 *
 * @see RestControllerAdvice
 * @see ResponseEntityExceptionHandler
 */
@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

  private final MessageTranslator messageTranslator;

  /**
   * Handles access denial failures raised when an authenticated request does
   * not have sufficient permissions to access the requested resource.
   *
   * @param ex the access denied exception that triggered the handler
   * @param request the HTTP servlet request associated with the failed access
   *     attempt
   * @return a response entity containing a standardized error response with the
   *     forbidden status, translated message, error code, and request path
   */
  @ExceptionHandler(AccessDeniedException.class)
  public ResponseEntity<ApiResponse<Void>> handleAccessDeniedException(
      final @NonNull AccessDeniedException ex,
      final @NonNull HttpServletRequest request) {
    final IamMessageCode code = IamMessageCode.FORBIDDEN;
    final String message = messageTranslator.translate(code);
    log.warn(
        "Access denied at {}: {}", request.getRequestURI(), ex.getMessage());

    return ResponseEntity.status(code.getHttpStatus())
        .body(
            ApiResponse.error(
                code.getCode(), message, request.getRequestURI()));
  }

  /**
   * Handles authentication failures raised when a request cannot be
   * authenticated.
   *
   * @param ex the authentication exception that triggered the handler
   * @param request the HTTP servlet request associated with the failed
   *     authentication attempt
   * @return a response entity containing a standardized error response with the
   *     unauthorized status, translated message, error code, and request path
   */
  @ExceptionHandler(AuthenticationException.class)
  public ResponseEntity<ApiResponse<Void>> handleAuthenticationException(
      final @NonNull AuthenticationException ex,
      final @NonNull HttpServletRequest request) {
    final IamMessageCode code = IamMessageCode.UNAUTHORIZED;
    final String message = messageTranslator.translate(code);
    log.warn(
        "Authentication failed at {}: {}",
        request.getRequestURI(),
        ex.getMessage());

    return ResponseEntity.status(code.getHttpStatus())
        .body(
            ApiResponse.error(
                code.getCode(), message, request.getRequestURI()));
  }

  /**
   * Handles business-rule violations raised by application domain logic.
   *
   * @param ex the business exception that triggered the handler
   * @param request the HTTP servlet request associated with the failed
   *     operation
   * @return a response entity containing a standardized error response with the
   *     exception HTTP status, translated message, error code, and request path
   */
  @ExceptionHandler(BusinessException.class)
  public ResponseEntity<ApiResponse<Void>> handleBusinessException(
      final @NonNull BusinessException ex,
      final @NonNull HttpServletRequest request) {
    final String code = ex.getMessageCode().getCode();
    final String message =
        messageTranslator.translate(ex.getMessageCode(), ex.getArgs());
    log.warn(
        "BusinessException [{}] at {}: {}",
        code,
        request.getRequestURI(),
        message);

    return ResponseEntity.status(ex.getHttpStatus())
        .body(ApiResponse.error(code, message, request.getRequestURI()));
  }

  /**
   * Handles constraint violation failures raised during request validation.
   *
   * @param ex the constraint violation exception containing validation errors
   * @param request the HTTP servlet request associated with the failed
   *     validation
   * @return a response entity containing a standardized validation error
   *     response with the translated message, error code, field error details,
   *     and request path
   */
  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ApiResponse<Void>> handleConstraintViolation(
      final @NonNull ConstraintViolationException ex,
      final @NonNull HttpServletRequest request) {
    final List<ApiResponse.FieldErrorDetail> errors =
        ex.getConstraintViolations().stream()
            .map(v ->
                ApiResponse.FieldErrorDetail.builder()
                    .field(v.getPropertyPath().toString())
                    .message(v.getMessage())
                    .build())
            .toList();

    final CommonMessageCode code = CommonMessageCode.VALIDATION_FAILED;
    final String message = messageTranslator.translate(code);

    log.warn("Validation failed at {}: {}", request.getRequestURI(), message);

    return ResponseEntity.status(code.getHttpStatus())
        .body(
            ApiResponse.validationError(
                code.getCode(), message, errors, request.getRequestURI()));
  }

  /**
   * Handles data integrity violations raised when a request conflicts with
   * persisted data constraints.
   *
   * @param ex the data integrity violation exception that triggered the handler
   * @param request the HTTP servlet request associated with the failed
   *     operation
   * @return a response entity containing a standardized error response with the
   *     conflict status, translated message, error code, and request path
   */
  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<ApiResponse<Void>> handleDataIntegrityViolation(
      final @NonNull DataIntegrityViolationException ex,
      final @NonNull HttpServletRequest request) {
    final CommonMessageCode code = CommonMessageCode.RESOURCE_CONFLICT;
    final String message = messageTranslator.translate(code);
    log.warn(
        "Data integrity violation at {}: {}",
        request.getRequestURI(),
        ex.getMostSpecificCause().getMessage());

    return ResponseEntity.status(code.getHttpStatus())
        .body(
            ApiResponse.error(
                code.getCode(), message, request.getRequestURI()));
  }

  /**
   * Handles optimistic locking conflicts raised when a persisted entity has
   * been concurrently modified.
   *
   * @param ex the optimistic locking exception that triggered the handler
   * @param request the HTTP servlet request associated with the failed
   *     operation
   * @return a response entity containing a standardized error response with the
   *     conflict status, translated message, error code, and request path
   */
  @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
  public ResponseEntity<ApiResponse<Void>> handleOptimisticLock(
      final @NonNull ObjectOptimisticLockingFailureException ex,
      final @NonNull HttpServletRequest request) {
    final CommonMessageCode code = CommonMessageCode.OPTIMISTIC_LOCK_CONFLICT;
    final String message = messageTranslator.translate(code);
    log.warn(
        "Optimistic lock conflict at {}: {}",
        request.getRequestURI(),
        ex.getMessage());

    return ResponseEntity.status(code.getHttpStatus())
        .body(
            ApiResponse.error(
                code.getCode(), message, request.getRequestURI()));
  }

  /**
   * Handles method argument type mismatch failures raised when a request
   * parameter, path variable, or other bound value cannot be converted to the
   * expected type.
   *
   * @param ex the type mismatch exception that triggered the handler
   * @param request the HTTP servlet request associated with the invalid request
   * @return a response entity containing a standardized error response with the
   *     bad request status, translated message, error code, and request path
   */
  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<ApiResponse<Void>> handleTypeMismatch(
      final @NonNull MethodArgumentTypeMismatchException ex,
      final @NonNull HttpServletRequest request) {
    final CommonMessageCode code = CommonMessageCode.INVALID_REQUEST;
    final String message = messageTranslator.translate(code);
    log.warn(
        "Type mismatch at {}: {}", request.getRequestURI(), ex.getMessage());

    return ResponseEntity.status(code.getHttpStatus())
        .body(
            ApiResponse.error(
                code.getCode(), message, request.getRequestURI()));
  }

  /**
   * Handles unexpected exceptions that are not matched by more specific
   * exception handlers.
   *
   * @param ex the unhandled exception that triggered the handler
   * @param request the HTTP servlet request associated with the failed
   *     operation
   * @return a response entity containing a standardized error response with the
   *     internal server error status, translated message, error code, and
   *     request path
   */
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiResponse<Void>> handleUnhandledException(
      final Exception ex, final @NonNull HttpServletRequest request) {
    final CommonMessageCode code = CommonMessageCode.INTERNAL_SERVER_ERROR;
    final String message = messageTranslator.translate(code);
    log.error("Unhandled exception at {}", request.getRequestURI(), ex);

    return ResponseEntity.status(code.getHttpStatus())
        .body(
            ApiResponse.error(
                code.getCode(), message, request.getRequestURI()));
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(
      final @NonNull MethodArgumentNotValidException ex,
      final HttpHeaders headers,
      final HttpStatusCode status,
      final WebRequest request) {
    final List<ApiResponse.FieldErrorDetail> errors =
        ex.getBindingResult().getFieldErrors().stream()
            .map(GlobalExceptionHandler::toFieldError)
            .toList();

    final CommonMessageCode code = CommonMessageCode.VALIDATION_FAILED;
    final String message = messageTranslator.translate(code);
    final String path = extractPath(request);

    final ApiResponse<Void> body =
        ApiResponse.validationError(code.getCode(), message, errors, path);
    return handleExceptionInternal(
        ex, body, headers, code.getHttpStatus(), request);
  }

  @Override
  protected ResponseEntity<Object> handleHttpMessageNotReadable(
      final @NonNull HttpMessageNotReadableException ex,
      final HttpHeaders headers,
      final HttpStatusCode status,
      final WebRequest request) {
    final CommonMessageCode code = CommonMessageCode.INVALID_REQUEST;
    final String message = messageTranslator.translate(code);
    final String path = extractPath(request);
    log.warn("Unreadable HTTP message at {}: {}", path, ex.getMessage());

    final ApiResponse<Void> body =
        ApiResponse.error(code.getCode(), message, path);
    return handleExceptionInternal(
        ex, body, headers, code.getHttpStatus(), request);
  }

  /**
   * Extracts the request path from the given web request.
   *
   * @param request the web request from which to extract the path
   * @return the servlet request URI when available, otherwise the request
   *     description without the leading URI prefix
   */
  private static String extractPath(final WebRequest request) {
    if (request instanceof final ServletWebRequest servletWebRequest) {
      return servletWebRequest.getRequest().getRequestURI();
    }
    return request.getDescription(false).replace("uri=", "");
  }

  /**
   * Converts a validation field error into a standardized field error detail.
   *
   * @param error the field error containing the rejected field name and
   *     validation message
   * @return a field error detail containing the field name and default
   *     validation message
   */
  private static ApiResponse.FieldErrorDetail toFieldError(
      final @NonNull FieldError error) {
    return ApiResponse.FieldErrorDetail.builder()
        .field(error.getField())
        .message(error.getDefaultMessage())
        .build();
  }
}
