package com.nthn.tourflowbackend.common.audit;

import com.nthn.tourflowbackend.common.constant.message.AuditMessageCode;
import com.nthn.tourflowbackend.common.exception.EntityAccessException;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.stereotype.Component;

/**
 * Provides custom auditing behavior for entities alongside Spring Data JPA's
 * {@link AuditingEntityListener}.
 *
 * <p>This listener assigns deletion metadata and audit fields when an entity is
 * updated. Marking an entity deleted through {@link
 * BaseAuditEntity#setDeleted(boolean)} dirties its persisted audit state and
 * triggers the update callback.
 *
 * <p>It uses reflection to inspect the fields of the entity for the presence of
 * {@link DeletedDate} and {@link DeletedBy} annotations and populates them
 * accordingly.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CustomAuditingEntityListener {

  /**
   * A constant representing the field name "createdBy" in an entity. It is
   * typically used in auditing contexts to denote the user responsible for
   * creating the entity. This field is expected to store information about the
   * creator of the entity, such as a username or user ID.
   *
   * <p>This constant facilitates consistency and reduces the likelihood of
   * hardcoding errors when referring to the "createdBy" field across the
   * codebase.
   */
  private static final String CREATED_BY = "createdBy";

  /**
   * Represents the field name for the creation date in entities.
   *
   * <p>This constant is used in auditing processes to identify and manage the
   * creation timestamp of an entity. It denotes the property used to track when
   * the entity was initially created in the system.
   */
  private static final String CREATED_DATE = "createdDate";

  /**
   * Represents the identifier of the user who last modified an entity.
   *
   * <p>This constant is typically used as the field name for auditing purposes
   * to store or retrieve the user responsible for the most recent modification
   * of an entity within the application.
   *
   * <p>It is primarily used in conjunction with event listeners or auditing
   * mechanisms to provide traceability and accountability for changes made to
   * entities.
   */
  private static final String LAST_MODIFIED_BY = "lastModifiedBy";

  /**
   * Represents the name of the auditing field used to store the timestamp of
   * the last modification made to an entity. This constant is used primarily
   * for referencing the field name programmatically in auditing processes or
   * reflective operations.
   *
   * <p>The field typically holds a date or timestamp value indicating when the
   * entity was last updated.
   */
  private static final String LAST_MODIFIED_DATE = "lastModifiedDate";

  private final AuditorAware<Account> accountAuditorAware;

  /**
   * Sets the creation-related auditing fields for the given target entity. This
   * method is invoked before persisting the entity to ensure that fields such
   * as "createdDate" and "createdBy" are populated with appropriate values.
   *
   * @param target the entity for which creation-specific auditing fields need
   *     to be set
   */
  @PrePersist
  public void setCreatedOn(final BaseAuditEntity<?> target) {
    updateAuditFields(target, true);
  }

  /**
   * Sets or updates the auditing fields for the provided entity when an update
   * operation occurs. This method is triggered before the persistence context
   * is updated with changes to the entity.
   *
   * @param target the entity for which the auditing fields (e.g., last modified
   *     date, last modified by) should be set or updated
   */
  @PreUpdate
  public void setUpdatedOn(final BaseAuditEntity<?> target) {
    updateAuditFields(target, false);
  }

  /**
   * Sets the value of a field in the provided {@code baseEntity} if it is
   * annotated with specific annotations such as {@link DeletedBy} or {@link
   * DeletedDate}. Depending on the annotation present, the field value is
   * updated accordingly:
   *
   * <ul>
   *   <li>If annotated with {@link DeletedBy}, it is set to the current
   *       auditor's value.
   *   <li>If annotated with {@link DeletedDate}, it is set to the current
   *       timestamp. Missing auditors are reported by the entity auditing flow;
   *       field access failures are propagated as exceptions.
   * </ul>
   *
   * @param baseEntity the entity object whose field needs to be updated based
   *     on annotation
   * @param declaredField the field object to be inspected and updated if
   *     annotated
   */
  private void setFieldIfAnnotated(
      final BaseAuditEntity<?> baseEntity, @NonNull final Field declaredField) {
    try {
      if (declaredField.isAnnotationPresent(DeletedBy.class)) {
        final Optional<Account> auditor =
            accountAuditorAware.getCurrentAuditor();
        if (auditor.isPresent()) {
          setFieldValue(declaredField, baseEntity, auditor.get());
        } else {
          log.warn(
              "No auditor is available for deleted {} with id={}",
              baseEntity.getClass().getSimpleName(),
              baseEntity.getId());
        }
      } else if (declaredField.isAnnotationPresent(DeletedDate.class)
          && baseEntity.getDeletedDate().isEmpty()) {
        setFieldValue(declaredField, baseEntity, LocalDateTime.now());
      }

    } catch (final RuntimeException exception) {
      throw new EntityAccessException(
          AuditMessageCode.ANNOTATED_FIELD_SET_FAILED,
          exception,
          declaredField.getName());
    }
  }

  /**
   * Updates the auditing fields for the specified entity. If the entity is
   * marked as deleted and the {@code deletedDate} is not set, it processes
   * fields annotated with {@code DeletedBy} or {@code DeletedDate} using
   * reflection. Additionally, it sets fields for audit information such as
   * creation or modification timestamps and user details.
   *
   * @param baseEntity the entity for which auditing fields need to be updated
   * @param isCreate a flag indicating whether the operation is for entity
   *     creation. If {@code true}, creation-specific fields such as {@code
   *     createdDate} and {@code createdBy} are set
   */
  private void updateAuditFields(
      @NonNull final BaseAuditEntity<?> baseEntity, final boolean isCreate) {
    if (baseEntity.isDeleted()) {
      Class<?> current = baseEntity.getClass();
      while (null != current && Object.class != current) {
        Arrays.stream(current.getDeclaredFields())
            .forEach(field -> setFieldIfAnnotated(baseEntity, field));
        current = current.getSuperclass();
      }
    }

    final Optional<Account> currentAuditor =
        accountAuditorAware.getCurrentAuditor();
    if (currentAuditor.isEmpty() && !baseEntity.isDeleted()) {
      log.warn(
          "No auditor is available for {} with id={}",
          baseEntity.getClass().getSimpleName(),
          baseEntity.getId());
    }

    final LocalDateTime now = LocalDateTime.now();
    setIfFieldExists(baseEntity, LAST_MODIFIED_DATE, now);
    setIfFieldExists(baseEntity, LAST_MODIFIED_BY, currentAuditor.orElse(null));
    if (isCreate) {
      setIfFieldExists(baseEntity, CREATED_DATE, now);
      setIfFieldExists(baseEntity, CREATED_BY, currentAuditor.orElse(null));
    }
  }

  /**
   * Resolves the public setter method named {@code setterName} on {@code
   * targetClass} that accepts the given field's declared type. A field may be
   * declared with a concrete type (e.g. {@code AccountEntity}, required for JPA
   * {@code @ManyToOne} mapping) while its setter is declared against a broader
   * {@code model/} interface type (e.g. {@code Account}), per the project's
   * Entity-vs-Model boundary convention — so the lookup matches by
   * assignability rather than requiring an exact parameter-type match.
   *
   * @param targetClass the class to search for the setter; must not be {@code
   *     null}
   * @param setterName the setter method name; must not be {@code null}
   * @param fieldType the field's declared type; must not be {@code null}
   * @param fieldName the field name, used only for the error message; must not
   *     be {@code null}
   * @return the matching setter method; never {@code null}
   * @throws com.nthn.tourflowbackend.common.exception.EntityAccessException if
   *     no matching setter method exists
   */
  private static @NonNull Method findSetter(
      final @NonNull Class<?> targetClass,
      final String setterName,
      final Class<?> fieldType,
      final String fieldName) {
    return Arrays.stream(targetClass.getMethods())
        .filter(method -> Objects.equals(setterName, method.getName()))
        .filter(method -> 1 == method.getParameterCount())
        .filter(
            method -> method.getParameterTypes()[0].isAssignableFrom(fieldType))
        .findFirst()
        .orElseThrow(() -> {
          log.error(
              "No setter found for field {} in class {}",
              fieldName,
              targetClass.getName());
          return new EntityAccessException(
              AuditMessageCode.SETTER_NOT_FOUND, fieldName);
        });
  }

  /**
   * Sets the value of the specified field on the provided target object using
   * reflection. This method attempts to invoke the appropriate setter method
   * for the given field. If no suitable setter is found or if an error occurs
   * during invocation, an {@link EntityAccessException} is thrown with an
   * appropriate message.
   *
   * @param field the field to be set must not be null
   * @param target the object on which the field value is to be set must not be
   *     null
   * @param value the value to be set on the field can be null
   * @throws EntityAccessException if no setter method exists for the field, or
   *     if there is an error executing the setter
   */
  private static void setFieldValue(
      @NonNull final Field field,
      @NonNull final Object target,
      final Object value) {
    final String fieldName = field.getName();
    final String setterName =
        MessageFormat.format(
            "set{0}{1}",
            fieldName.substring(0, 1).toUpperCase(Locale.ROOT),
            fieldName.substring(1));
    final Method setter =
        findSetter(target.getClass(), setterName, field.getType(), fieldName);
    try {
      setter.invoke(target, value);
    } catch (final IllegalAccessException | InvocationTargetException e) {
      final Object entityId =
          target instanceof BaseAuditEntity<?> baseEntity
              ? baseEntity.getId()
              : null;
      log.error(
          "Failed to invoke setter for field {} on {} with id={}",
          fieldName,
          target.getClass().getSimpleName(),
          entityId,
          e);
      throw new EntityAccessException(
          AuditMessageCode.SETTER_INVOCATION_FAILED, e, fieldName);
    }
  }

  /**
   * Attempts to set the value of the given field on the provided entity only if
   * the field exists in the class hierarchy.
   *
   * @param baseEntity the entity containing the field
   * @param fieldName the name of the field to be set
   * @param value the value to set the field to
   */
  private static void setIfFieldExists(
      @NonNull final BaseAuditEntity<?> baseEntity,
      final String fieldName,
      final Object value) {
    Class<?> current = baseEntity.getClass();
    while (null != current && Object.class != current) {
      try {
        final Field field = current.getDeclaredField(fieldName);
        setFieldValue(field, baseEntity, value);
        return; // Field found and set, exit
      } catch (final NoSuchFieldException ignored) {
        current = current.getSuperclass();
      }
    }
    log.warn(
        "Field {} not found in the class hierarchy for {} with id={}",
        fieldName,
        baseEntity.getClass().getSimpleName(),
        baseEntity.getId());
  }
}
