package com.nthn.tourflowbackend.common.i18n;

import com.nthn.tourflowbackend.common.constant.message.LocalizedMessageCode;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

/**
 * Resolves application message codes into localized text using the configured
 * Spring {@link MessageSource}.
 *
 * <p>The current locale is obtained from {@link LocaleContextHolder}. The
 * supplied {@link LocalizedMessageCode} provides the message key used for
 * lookup. If no matching localized resource is found, the message code itself
 * is returned as the default message.
 *
 * <p>Message arguments are forwarded to the underlying message source for
 * placeholder interpolation.
 */
@Component
@RequiredArgsConstructor
public class MessageTranslator {

  private final MessageSource messageSource;

  /**
   * Translates the supplied localized message code into a message for the
   * current locale.
   *
   * <p>If no localized message is found for the code, the message code itself
   * is returned. Supplied arguments are passed to the message source for
   * placeholder interpolation.
   *
   * @param messageCode the localized message code to resolve
   * @param args optional arguments used to interpolate placeholders in the
   *     resolved message
   * @return the localized message for the current locale, or the message code
   *     if no localized message is found
   */
  public String translate(
      final @NonNull LocalizedMessageCode messageCode, final Object... args) {
    return messageSource.getMessage(
        messageCode.getCode(),
        args,
        messageCode.getCode(),
        LocaleContextHolder.getLocale());
  }
}
