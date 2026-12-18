package com.nthn.tourflowbackend.security.handler;

import com.nthn.tourflowbackend.common.constant.message.IamMessageCode;
import com.nthn.tourflowbackend.common.i18n.MessageTranslator;
import com.nthn.tourflowbackend.common.response.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/**
 * Returns a localized {@code ApiResponse} JSON payload for unauthenticated
 * requests rejected by the security filter chain.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class JsonAuthenticationEntryPoint implements AuthenticationEntryPoint {
  private final MessageTranslator messageTranslator;
  private final ObjectMapper objectMapper;

  /**
   * Writes HTTP 401 JSON response using {@link IamMessageCode#UNAUTHORIZED}.
   *
   * @param request incoming HTTP request
   * @param response outgoing HTTP response
   * @param authException authentication failure cause
   * @throws IOException if writing the response stream fails
   */
  @Override
  public void commence(
      final @NonNull HttpServletRequest request,
      final @NonNull HttpServletResponse response,
      final @NonNull AuthenticationException authException)
      throws IOException, ServletException {
    final IamMessageCode code = IamMessageCode.UNAUTHORIZED;
    final String message = messageTranslator.translate(code);

    log.warn(
        "Unauthorized request at {}: {}",
        request.getRequestURI(),
        authException.getMessage());

    response.setStatus(code.getHttpStatus().value());
    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setCharacterEncoding(StandardCharsets.UTF_8.name());

    final ApiResponse<Void> apiResponse =
        ApiResponse.error(code.getCode(), message, request.getRequestURI());
    objectMapper.writeValue(response.getWriter(), apiResponse);
  }
}
