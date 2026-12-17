package com.nthn.tourflowbackend.modules.iam.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.iam.model.Permission;
import com.nthn.tourflowbackend.modules.iam.model.Role;
import com.nthn.tourflowbackend.modules.iam.model.RolePermission;
import com.nthn.tourflowbackend.modules.iam.model.RolePermissionId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "role_permission")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class RolePermissionEntity extends BaseAuditEntity<RolePermissionId>
    implements RolePermission {

  @EmbeddedId private RolePermissionId id;

  @MapsId("permissionId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "permission_id", nullable = false)
  private PermissionEntity permission;

  @MapsId("roleId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "role_id", nullable = false)
  private RoleEntity role;

  @Override
  public RolePermission setPermission(final Permission permission) {
    this.permission = (PermissionEntity) permission;
    return this;
  }

  @Override
  public RolePermission setRole(final Role role) {
    this.role = (RoleEntity) role;
    return this;
  }
}
