package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.util.List;

public interface Role extends CustomAuditable<Integer> {

  List<AccountRole> getAccountRoles();

  Role setAccountRoles(List<AccountRole> accountRoles);

  String getCode();

  Role setCode(String code);

  String getDescription();

  Role setDescription(String description);

  String getName();

  Role setName(String name);

  List<RolePermission> getRolePermissions();

  Role setRolePermissions(List<RolePermission> rolePermissions);
}
