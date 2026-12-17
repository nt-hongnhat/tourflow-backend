package com.nthn.tourflowbackend.modules.iam.repository.impl;

import com.nthn.tourflowbackend.modules.iam.entity.RoleEntity;
import com.nthn.tourflowbackend.modules.iam.model.Role;
import com.nthn.tourflowbackend.modules.iam.repository.RoleRepository;
import com.nthn.tourflowbackend.modules.iam.repository.jpa.RoleJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RoleRepositoryImpl implements RoleRepository {

  private final RoleJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByCode(final String code) {
    return jpaRepository.existsByCode(code);
  }

  @Override
  public List<Role> findAll() {
    return jpaRepository.findAll().stream().map(r -> (Role) r).toList();
  }

  @Override
  public Optional<Role> findByCode(final String code) {
    return jpaRepository.findByCode(code).map(r -> r);
  }

  @Override
  public Optional<Role> findById(final Integer id) {
    return jpaRepository.findById(id).map(r -> r);
  }

  @Override
  public Role save(final Role role) {
    return jpaRepository.save(toEntity(role));
  }

  private static RoleEntity toEntity(final Role role) {
    if (role instanceof final RoleEntity entity) {
      return entity;
    }
    final RoleEntity entity = new RoleEntity();
    entity.setId(role.getId());
    entity.setCode(role.getCode());
    entity.setName(role.getName());
    entity.setDescription(role.getDescription());
    return entity;
  }
}
