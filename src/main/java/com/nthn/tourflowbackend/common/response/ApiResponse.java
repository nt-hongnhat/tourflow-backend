package com.nthn.tourflowbackend.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.nthn.tourflowbackend.common.constant.message.CommonMessageCode;
import java.time.Instant;
import java.util.List;
import lombok.Builder;
import lombok.Getter;

/**
 * Standard response envelope returned by API endpoints.
 *
 * <p>Encapsulates the operation result, response code, human-readable message,
 * optional payload, optional validation errors, request path, success flag, and
 * creation timestamp. Successful responses can be created with the success
 * factory methods, while general and validation failures can be created with
 * the error and validationError factory methods. Null-valued fields are omitted
 * from JSON serialization.
 *
 * @param <T> type of payload contained in the response
 */
@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

  private final String code;
  private final T data;
  private final List<FieldErrorDetail> errors;
  private final String message;
  private final String path;
  private final boolean success;
  @Builder.Default private final Instant timestamp = Instant.now();

  /**
   * Creates an unsuccessful API response with the specified error details and
   * request path.
   *
   * @param <T> the type of payload expected by the response
   * @param code the error code identifying the failure
   * @param message the human-readable error message
   * @param path the request path associated with the error
   * @return an API response marked as unsuccessful and populated with the
   *     provided error details
   */
  public static <T> ApiResponse<T> error(
      final String code, final String message, final String path) {
    return ApiResponse.<T>builder()
        .success(false)
        .code(code)
        .message(message)
        .path(path)
        .build();
  }

  /**
   * Creates a successful API response with the specified response code,
   * message, and payload.
   *
   * @param <T> the type of payload contained in the response
   * @param code the response code identifying the successful operation
   * @param message the human-readable success message
   * @param data the payload to include in the response
   * @return an API response marked as successful and populated with the
   *     provided details
   */
  public static <T> ApiResponse<T> success(
      final String code, final String message, final T data) {
    return ApiResponse.<T>builder()
        .success(true)
        .code(code)
        .message(message)
        .data(data)
        .build();
  }

  /**
   * Creates a successful API response with the default success code, message,
   * and the specified payload.
   *
   * @param <T> the type of payload contained in the response
   * @param data the payload to include in the response
   * @return an API response marked as successful and populated with the
   *     specified payload
   */
  public static <T> ApiResponse<T> success(final T data) {
    return ApiResponse.<T>builder()
        .success(true)
        .code(CommonMessageCode.SUCCESS.getCode())
        .message("Success")
        .data(data)
        .build();
  }

  /**
   * Creates an unsuccessful API response for validation failures with
   * field-level error details and the associated request path.
   *
   * @param <T> the type of payload expected by the response
   * @param code the error code identifying the validation failure
   * @param message the human-readable validation error message
   * @param errors the list of field-level validation error details
   * @param path the request path associated with the validation error
   * @return an API response marked as unsuccessful and populated with the
   *     provided validation details
   */
  public static <T> ApiResponse<T> validationError(
      final String code,
      final String message,
      final List<FieldErrorDetail> errors,
      final String path) {
    return ApiResponse.<T>builder()
        .success(false)
        .code(code)
        .message(message)
        .errors(errors)
        .path(path)
        .build();
  }

  /**
   * Describes a field-level validation error returned in an API response.
   *
   * <p>Captures the name or path of the invalid field together with a
   * human-readable message explaining the validation failure. Instances are
   * intended to be used as entries in validation error responses.
   */
  @Getter
  @Builder
  public static class FieldErrorDetail {
    private final String field;
    private final String message;
  }
}
