package com.nthn.tourflowbackend.modules.iam.repository.jpa;

import com.nthn.tourflowbackend.modules.iam.entity.RolePermissionEntity;
import com.nthn.tourflowbackend.modules.iam.model.RolePermissionId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolePermissionJpaRepository
    extends JpaRepository<RolePermissionEntity, RolePermissionId> {

  List<RolePermissionEntity> findAllByPermission_Id(Integer permissionId);

  List<RolePermissionEntity> findAllByRole_Id(Integer roleId);
}
