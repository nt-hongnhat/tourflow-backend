package com.nthn.tourflowbackend.modules.iam.repository.impl;

import com.nthn.tourflowbackend.modules.iam.entity.PermissionEntity;
import com.nthn.tourflowbackend.modules.iam.entity.RoleEntity;
import com.nthn.tourflowbackend.modules.iam.entity.RolePermissionEntity;
import com.nthn.tourflowbackend.modules.iam.model.RolePermission;
import com.nthn.tourflowbackend.modules.iam.model.RolePermissionId;
import com.nthn.tourflowbackend.modules.iam.repository.RolePermissionRepository;
import com.nthn.tourflowbackend.modules.iam.repository.jpa.RolePermissionJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RolePermissionRepositoryImpl implements RolePermissionRepository {

  private final RolePermissionJpaRepository jpaRepository;

  @Override
  public void deleteById(final RolePermissionId id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<RolePermission> findAllByPermissionId(
      final Integer permissionId) {
    return jpaRepository.findAllByPermission_Id(permissionId).stream()
        .map(rp -> (RolePermission) rp)
        .toList();
  }

  @Override
  public List<RolePermission> findAllByRoleId(final Integer roleId) {
    return jpaRepository.findAllByRole_Id(roleId).stream()
        .map(rp -> (RolePermission) rp)
        .toList();
  }

  @Override
  public Optional<RolePermission> findById(final RolePermissionId id) {
    return jpaRepository.findById(id).map(rp -> rp);
  }

  @Override
  public RolePermission save(final RolePermission rolePermission) {
    return jpaRepository.save(toEntity(rolePermission));
  }

  private static RolePermissionEntity toEntity(final RolePermission rp) {
    if (rp instanceof final RolePermissionEntity entity) {
      return entity;
    }
    final RolePermissionEntity entity = new RolePermissionEntity();
    entity.setId(rp.getId());
    switch (rp.getRole()) {
      case final RoleEntity role -> entity.setRole(role);
      case null, default -> {}
    }
    if (rp.getPermission() instanceof final PermissionEntity perm) {
      entity.setPermission(perm);
    }
    return entity;
  }
}
