package com.nthn.tourflowbackend.common.response;

import com.nthn.tourflowbackend.common.constant.message.CommonMessageCode;
import com.nthn.tourflowbackend.common.i18n.MessageTranslator;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

/**
 * Global response body advice that normalizes successful controller responses
 * into the standard {@link ApiResponse} envelope.
 *
 * <p>Applies to REST controllers in the configured application package and
 * wraps response bodies that are not already {@link ApiResponse} instances.
 * Successful responses are enriched with the common success code and a
 * localized success message resolved through {@link MessageTranslator}.
 *
 * <p>Responses are left unchanged when they are already wrapped, when the
 * declared response type is a byte array, when the request targets API
 * documentation endpoints, or when the response status represents a client or
 * server error.
 *
 * <p>Handles {@link StringHttpMessageConverter} responses specially by
 * serializing the wrapped response to JSON and setting the response content
 * type to {@link MediaType#APPLICATION_JSON}, preventing converter type
 * mismatches for string response bodies.
 */
@RestControllerAdvice(basePackages = "com.nthn.tourflowbackend")
@RequiredArgsConstructor
public class ApiResponseBodyAdvice implements ResponseBodyAdvice<Object> {

  private final MessageTranslator messageTranslator;
  private final ObjectMapper objectMapper;

  @Override
  public boolean supports(
      final @NonNull MethodParameter returnType,
      final Class<? extends HttpMessageConverter<?>> converterType) {
    final Class<?> parameterType = returnType.getParameterType();
    if (ApiResponse.class.isAssignableFrom(parameterType)) {
      return false;
    }
    return !byte[].class.isAssignableFrom(parameterType);
  }

  @Override
  public Object beforeBodyWrite(
      final Object body,
      final MethodParameter returnType,
      final MediaType selectedContentType,
      final Class<? extends HttpMessageConverter<?>> selectedConverterType,
      final ServerHttpRequest request,
      final ServerHttpResponse response) {
    if (body instanceof ApiResponse<?>) {
      return body;
    }

    // Bỏ qua các endpoint tài liệu API nếu có dùng springdoc/swagger
    final String path = request.getURI().getPath();
    if (path.startsWith("/v3/api-docs") || path.startsWith("/swagger-ui")) {
      return body;
    }

    final int statusCode = extractStatusCode(response);
    if (HttpStatus.BAD_REQUEST.value() <= statusCode) {
      return body;
    }

    final String code = CommonMessageCode.SUCCESS.getCode();
    final String message =
        messageTranslator.translate(CommonMessageCode.SUCCESS);
    final ApiResponse<Object> wrapped =
        ApiResponse.success(code, message, body);

    // StringHttpMessageConverter yêu cầu trả về String, nếu trả ApiResponse sẽ
    // gây ClassCastException
    if (StringHttpMessageConverter.class.isAssignableFrom(
        selectedConverterType)) {
      response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
      try {
        return objectMapper.writeValueAsString(wrapped);
      } catch (final JacksonException ex) {
        throw new IllegalStateException("Failed to serialize ApiResponse", ex);
      }
    }

    return wrapped;
  }

  /**
   * Extracts the HTTP status code from the given server response.
   *
   * @param response the server response from which to obtain the status code
   * @return the servlet response status code when available, otherwise the HTTP
   *     OK status code
   */
  private static int extractStatusCode(final ServerHttpResponse response) {
    return response instanceof final ServletServerHttpResponse servletResponse
        ? servletResponse.getServletResponse().getStatus()
        : HttpStatus.OK.value();
  }
}
