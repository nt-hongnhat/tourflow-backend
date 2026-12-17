package com.nthn.tourflowbackend.modules.iam.repository.impl;

import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.entity.AccountRoleEntity;
import com.nthn.tourflowbackend.modules.iam.entity.RoleEntity;
import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
import com.nthn.tourflowbackend.modules.iam.model.AccountRoleId;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRoleRepository;
import com.nthn.tourflowbackend.modules.iam.repository.jpa.AccountRoleJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AccountRoleRepositoryImpl implements AccountRoleRepository {

  private final AccountRoleJpaRepository jpaRepository;

  @Override
  public void deleteById(final AccountRoleId id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<AccountRole> findAllByAccountId(final Integer accountId) {
    return jpaRepository.findAllByAccount_Id(accountId).stream()
        .map(ar -> (AccountRole) ar)
        .toList();
  }

  @Override
  public List<AccountRole> findAllByRoleId(final Integer roleId) {
    return jpaRepository.findAllByRole_Id(roleId).stream()
        .map(ar -> (AccountRole) ar)
        .toList();
  }

  @Override
  public Optional<AccountRole> findById(final AccountRoleId id) {
    return jpaRepository.findById(id).map(ar -> ar);
  }

  @Override
  public AccountRole save(final AccountRole accountRole) {
    return jpaRepository.save(toEntity(accountRole));
  }

  private static AccountRoleEntity toEntity(final AccountRole ar) {
    if (ar instanceof final AccountRoleEntity entity) {
      return entity;
    }
    final AccountRoleEntity entity = new AccountRoleEntity();
    entity.setId(ar.getId());
    switch (ar.getAccount()) {
      case final AccountEntity acc -> entity.setAccount(acc);
      case null, default -> {}
    }
    if (ar.getRole() instanceof final RoleEntity role) {
      entity.setRole(role);
    }
    entity.setAssignedAt(ar.getAssignedAt());
    return entity;
  }
}
