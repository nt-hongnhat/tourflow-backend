package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import java.util.List;

public interface Permission extends CustomAuditable<Integer> {

  String getCode();

  Permission setCode(String code);

  String getDescription();

  Permission setDescription(String description);

  String getModule();

  Permission setModule(String module);

  List<RolePermission> getRolePermissions();

  Permission setRolePermissions(List<RolePermission> rolePermissions);

  String getName();

  Permission setName(String name);
}
