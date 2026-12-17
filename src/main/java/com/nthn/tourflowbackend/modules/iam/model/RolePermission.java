package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface RolePermission extends CustomAuditable<RolePermissionId> {

  Permission getPermission();

  RolePermission setPermission(Permission permission);

  Role getRole();

  RolePermission setRole(Role role);
}
