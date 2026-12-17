package com.nthn.tourflowbackend.modules.iam.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
import com.nthn.tourflowbackend.modules.iam.model.AccountRoleId;
import com.nthn.tourflowbackend.modules.iam.model.Role;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "account_role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class AccountRoleEntity extends BaseAuditEntity<AccountRoleId>
    implements AccountRole {

  @MapsId("accountId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "account_id", nullable = false)
  private AccountEntity account;

  @Column(name = "assigned_at", nullable = false)
  private LocalDateTime assignedAt;

  @EmbeddedId private AccountRoleId id;

  @MapsId("roleId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "role_id", nullable = false)
  private RoleEntity role;

  @Override
  public AccountRole setAccount(final Account account) {
    this.account = (AccountEntity) account;
    return this;
  }

  @Override
  public AccountRole setRole(final Role role) {
    this.role = (RoleEntity) role;
    return this;
  }
}
