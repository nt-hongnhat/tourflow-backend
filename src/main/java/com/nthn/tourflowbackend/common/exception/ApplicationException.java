package com.nthn.tourflowbackend.common.exception;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import lombok.Getter;
import org.jspecify.annotations.NonNull;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

/**
 * Custom exception class for handling application-specific exceptions. Extends
 * {@link RuntimeException} to provide unchecked exception capabilities.
 */
@Getter
public class ApplicationException extends RuntimeException {

  private final Object[] args;

  private final LocalizedMessageCode messageCode;

  /**
   * Constructs a new {@code ApplicationException} with the specified code and
   * arguments.
   *
   * @param messageCode the error code associated with the exception
   * @param args optional arguments providing additional context for the
   *     exception
   */
  ApplicationException(
      final LocalizedMessageCode messageCode, final Object @NonNull ... args) {
    this.args = args.clone();
    this.messageCode = messageCode;
  }

  /**
   * Constructs a new {@code ApplicationException} with the specified code,
   * cause, and arguments.
   *
   * @param messageCode the error code associated with the exception
   * @param cause the cause (which is saved for later retrieval by the {@link
   *     #getCause()} method). (A {@code null} value is permitted, and indicates
   *     that the cause is nonexistent or unknown.)
   * @param args optional arguments providing additional context for the
   *     exception
   */
  ApplicationException(
      final LocalizedMessageCode messageCode,
      final Throwable cause,
      final Object... args) {
    super(cause);
    this.args = args.clone();
    this.messageCode = messageCode;
  }

  /**
   * Retrieves the localized error message for this exception using the provided
   * {@link MessageSource}.
   *
   * @param messageSource The {@link MessageSource} to use for resolving the
   *     message.
   * @return The localized error message.
   */
  public String getMessage(@NonNull final MessageSource messageSource) {
    return messageSource.getMessage(
        messageCode.getCode(), args, LocaleContextHolder.getLocale());
  }
}
