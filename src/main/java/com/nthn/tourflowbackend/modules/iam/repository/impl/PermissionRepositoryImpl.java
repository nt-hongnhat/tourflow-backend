package com.nthn.tourflowbackend.modules.iam.repository.impl;

import com.nthn.tourflowbackend.modules.iam.entity.PermissionEntity;
import com.nthn.tourflowbackend.modules.iam.model.Permission;
import com.nthn.tourflowbackend.modules.iam.repository.PermissionRepository;
import com.nthn.tourflowbackend.modules.iam.repository.jpa.PermissionJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PermissionRepositoryImpl implements PermissionRepository {

  private final PermissionJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByCode(final String code) {
    return jpaRepository.existsByCode(code);
  }

  @Override
  public List<Permission> findAll() {
    return jpaRepository.findAll().stream().map(p -> (Permission) p).toList();
  }

  @Override
  public List<Permission> findAllByModule(final String module) {
    return jpaRepository.findAllByModule(module).stream()
        .map(p -> (Permission) p)
        .toList();
  }

  @Override
  public Optional<Permission> findByCode(final String code) {
    return jpaRepository.findByCode(code).map(p -> p);
  }

  @Override
  public Optional<Permission> findById(final Integer id) {
    return jpaRepository.findById(id).map(p -> p);
  }

  @Override
  public Permission save(final Permission permission) {
    return jpaRepository.save(toEntity(permission));
  }

  private static PermissionEntity toEntity(final Permission permission) {
    if (permission instanceof final PermissionEntity entity) {
      return entity;
    }
    final PermissionEntity entity = new PermissionEntity();
    entity.setId(permission.getId());
    entity.setCode(permission.getCode());
    entity.setName(permission.getName());
    entity.setModule(permission.getModule());
    entity.setDescription(permission.getDescription());
    return entity;
  }
}
