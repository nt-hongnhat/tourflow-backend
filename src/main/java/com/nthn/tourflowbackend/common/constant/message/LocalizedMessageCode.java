package com.nthn.tourflowbackend.common.constant.message;

import org.springframework.http.HttpStatus;

/**
 * Defines a common contract for application message-code constants that can be
 * resolved through localization resources and associated with an HTTP status.
 *
 * <p>Implementations represent named message keys, typically declared as enum
 * constants, whose code values correspond to entries in message bundles used by
 * the application. The associated {@link HttpStatus} indicates the HTTP
 * response status that should be used when the message code is returned as part
 * of an application response or exception handling flow.
 *
 * <p>This sealed interface restricts implementations to the permitted
 * message-code groups, allowing the application to maintain a controlled set of
 * localized message domains.
 */
public sealed interface LocalizedMessageCode
    permits AuditMessageCode,
        BookingMessageCode,
        CommonMessageCode,
        ContentMessageCode,
        IamMessageCode,
        InventoryMessageCode,
        LocationMessageCode,
        ProfileMessageCode,
        TourMessageCode {

  /**
   * Retrieves the message code string associated with this constant.
   *
   * @return the message code string encapsulated by the constant.
   */
  String getCode();

  /**
   * Retrieves the HTTP status associated with this message code.
   *
   * @return the HTTP status code.
   */
  HttpStatus getHttpStatus();

  /**
   * Retrieves the name of the constant as defined in the corresponding
   * enumeration.
   *
   * @return the name of the constant as a string.
   */
  String name();
}
