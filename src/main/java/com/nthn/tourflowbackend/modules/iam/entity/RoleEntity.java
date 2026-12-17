package com.nthn.tourflowbackend.modules.iam.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
import com.nthn.tourflowbackend.modules.iam.model.Role;
import com.nthn.tourflowbackend.modules.iam.model.RolePermission;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class RoleEntity extends BaseAuditEntity<Integer> implements Role {

  @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<AccountRoleEntity> accountRoles = new ArrayList<>();

  @Column(name = "code", length = 45, nullable = false)
  private String code;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<RolePermissionEntity> rolePermissions = new ArrayList<>();

  @Override
  @SuppressWarnings("unchecked")
  public List<AccountRole> getAccountRoles() {
    return (List<AccountRole>) (List<?>) accountRoles;
  }

  @Override
  public Role setAccountRoles(final List<AccountRole> accountRoles) {
    this.accountRoles =
        accountRoles == null
            ? new ArrayList<>()
            : accountRoles.stream()
                .map(AccountRoleEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<RolePermission> getRolePermissions() {
    return (List<RolePermission>) (List<?>) rolePermissions;
  }

  @Override
  public Role setRolePermissions(final List<RolePermission> rolePermissions) {
    this.rolePermissions =
        rolePermissions == null
            ? new ArrayList<>()
            : rolePermissions.stream()
                .map(RolePermissionEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
