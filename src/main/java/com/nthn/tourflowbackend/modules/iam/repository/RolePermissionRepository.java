package com.nthn.tourflowbackend.modules.iam.repository;

import com.nthn.tourflowbackend.modules.iam.model.RolePermission;
import com.nthn.tourflowbackend.modules.iam.model.RolePermissionId;
import java.util.List;
import java.util.Optional;

public interface RolePermissionRepository {

  void deleteById(RolePermissionId id);

  List<RolePermission> findAllByPermissionId(Integer permissionId);

  List<RolePermission> findAllByRoleId(Integer roleId);

  Optional<RolePermission> findById(RolePermissionId id);

  RolePermission save(RolePermission rolePermission);
}
