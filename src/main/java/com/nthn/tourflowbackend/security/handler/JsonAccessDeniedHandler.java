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
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/**
 * Returns a localized {@code ApiResponse} JSON payload for authenticated
 * requests that lack required authorities.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class JsonAccessDeniedHandler implements AccessDeniedHandler {

  private final MessageTranslator messageTranslator;
  private final ObjectMapper objectMapper;

  /**
   * Writes HTTP 403 JSON response using {@link
   * com.nthn.tourflowbackend.common.constant.message.IamMessageCode#FORBIDDEN}.
   *
   * @param request incoming HTTP request
   * @param response outgoing HTTP response
   * @param accessDeniedException authorization failure cause
   * @throws IOException if writing the response stream fails
   */
  @Override
  public void handle(
      final @NonNull HttpServletRequest request,
      final @NonNull HttpServletResponse response,
      final @NonNull AccessDeniedException accessDeniedException)
      throws IOException, ServletException {
    final IamMessageCode code = IamMessageCode.FORBIDDEN;
    final String message = messageTranslator.translate(code);

    log.warn(
        "Forbidden request at {}: {}",
        request.getRequestURI(),
        accessDeniedException.getMessage());

    response.setStatus(code.getHttpStatus().value());
    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setCharacterEncoding(StandardCharsets.UTF_8.name());

    final ApiResponse<Void> body =
        ApiResponse.error(code.getCode(), message, request.getRequestURI());
    objectMapper.writeValue(response.getWriter(), body);
  }
}
