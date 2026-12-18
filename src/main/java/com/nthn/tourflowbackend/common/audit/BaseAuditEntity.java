package com.nthn.tourflowbackend.common.audit;

import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Optional;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.SQLRestriction;
import org.jspecify.annotations.NonNull;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

/**
 * Represents a base entity class that provides common properties and behaviors
 * for all entities in the Book Thymeleaf application. This class implements the
 * {@link CustomAuditable} interface and serves as a superclass for other entity
 * classes.
 *
 * @param <I> the type of the entity's identifier
 */
@MappedSuperclass
@EntityListeners(CustomAuditingEntityListener.class)
@Getter
@Setter
@ToString
@NoArgsConstructor
@SuperBuilder
@SQLRestriction("deleted_at IS NULL")
public abstract class BaseAuditEntity<I> implements CustomAuditable<I> {
  /** The user who created this entity. */
  @CreatedBy
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "created_by", nullable = false)
  @ToString.Exclude
  private AccountEntity createdBy;

  /** The date and time when this entity was created. */
  @CreatedDate
  @ColumnDefault("CURRENT_TIMESTAMP")
  @Column(name = "created_at")
  private LocalDateTime createdDate;

  /** The user who deleted this entity. */
  @DeletedBy
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "deleted_by")
  @ToString.Exclude
  private AccountEntity deletedBy;

  /** The date and time when this entity was deleted. */
  @DeletedDate
  @Column(name = "deleted_at")
  private LocalDateTime deletedDate;

  /** A transient field indicating whether this entity is marked as deleted. */
  @Transient private boolean isDeleted;

  /** The user who last modified this entity. */
  @LastModifiedBy
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "last_modified_by", nullable = false)
  @ToString.Exclude
  private AccountEntity lastModifiedBy;

  /** The date and time when this entity was last modified. */
  @LastModifiedDate
  @Column(name = "last_modified_at")
  private LocalDateTime lastModifiedDate;

  /**
   * Returns the user who created this entity.
   *
   * @return An {@link Optional} containing the {@link Account} who created this
   *     entity.
   */
  @NonNull
  @Override
  public Optional<Account> getCreatedBy() {
    return Optional.of(createdBy);
  }

  /**
   * Sets the user who created this entity.
   *
   * @param createdBy The {@link Account} who created this entity.
   */
  @Override
  public void setCreatedBy(@NonNull final Account createdBy) {
    this.createdBy = (AccountEntity) createdBy;
  }

  /**
   * Returns the date and time when this entity was created.
   *
   * @return An {@link Optional} containing the {@link LocalDateTime} when this
   *     entity was created.
   */
  @NonNull
  @Override
  public Optional<LocalDateTime> getCreatedDate() {
    return Optional.of(createdDate);
  }

  /**
   * Sets the date and time when this entity was created.
   *
   * @param createdDate The {@link LocalDateTime} when this entity was created.
   */
  @Override
  public void setCreatedDate(@NonNull final LocalDateTime createdDate) {
    this.createdDate = createdDate;
  }

  /**
   * Returns the user who last modified this entity.
   *
   * @return An {@link Optional} containing the {@link Account} who last
   *     modified this entity.
   */
  @NonNull
  @Override
  public Optional<Account> getLastModifiedBy() {
    return Optional.of(lastModifiedBy);
  }

  /**
   * Sets the user who last modified this entity.
   *
   * @param lastModifiedBy The {@link Account} who last modified this entity.
   */
  @Override
  public void setLastModifiedBy(@NonNull final Account lastModifiedBy) {
    this.lastModifiedBy = (AccountEntity) lastModifiedBy;
  }

  /**
   * Returns the date and time when this entity was last modified.
   *
   * @return An {@link Optional} containing the {@link LocalDateTime} when this
   *     entity was last modified.
   */
  @NonNull
  @Override
  public Optional<LocalDateTime> getLastModifiedDate() {
    return Optional.of(lastModifiedDate);
  }

  /**
   * Sets the date and time when this entity was last modified.
   *
   * @param lastModifiedDate The {@link LocalDateTime} when this entity was last
   *     modified.
   */
  @Override
  public void setLastModifiedDate(
      @NonNull final LocalDateTime lastModifiedDate) {
    this.lastModifiedDate = lastModifiedDate;
  }

  /**
   * Returns the user who deleted this entity.
   *
   * @return An {@link Optional} containing the {@link Account} who deleted this
   *     entity.
   */
  @Override
  public Optional<Account> getDeletedBy() {
    return Optional.ofNullable(deletedBy);
  }

  /**
   * Sets the user who deleted this entity.
   *
   * @param deletedBy The {@link Account} who deleted this entity.
   * @return This {@link CustomAuditable} instance for method chaining.
   */
  @Override
  public CustomAuditable<I> setDeletedBy(final Account deletedBy) {
    this.deletedBy = (AccountEntity) deletedBy;
    return this;
  }

  /**
   * Returns the date and time when this entity was deleted.
   *
   * @return An {@link Optional} containing the {@link LocalDateTime} when this
   *     entity was deleted.
   */
  @Override
  public Optional<LocalDateTime> getDeletedDate() {
    return Optional.ofNullable(deletedDate);
  }

  /**
   * Sets the date and time when this entity was deleted.
   *
   * @param deletedDate The {@link LocalDateTime} when this entity was deleted.
   * @return This {@link CustomAuditable} instance for method chaining.
   */
  @Override
  public CustomAuditable<I> setDeletedDate(final LocalDateTime deletedDate) {
    this.deletedDate = deletedDate;
    return this;
  }

  /**
   * Marks this entity as deleted and dirties its persisted audit state.
   *
   * <p>The transient deletion flag alone does not trigger a Hibernate update.
   * Updating {@code lastModifiedDate} makes a managed entity dirty so the
   * auditing callback can persist the deletion metadata.
   *
   * @param deleted whether this entity is marked as deleted
   */
  @Override
  public void setDeleted(final boolean deleted) {
    this.isDeleted = deleted;
    if (deleted) {
      lastModifiedDate = LocalDateTime.now();
    }
  }

  /**
   * Checks if this entity is new (i.e., has not yet been persisted).
   *
   * @return {@code true} if the entity's ID is null, {@code false} otherwise.
   */
  @Override
  public boolean isNew() {
    return null == getId();
  }
}
