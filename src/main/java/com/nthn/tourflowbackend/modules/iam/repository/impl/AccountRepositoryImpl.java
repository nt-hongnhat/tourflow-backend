package com.nthn.tourflowbackend.modules.iam.repository.impl;

import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.iam.repository.jpa.AccountJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AccountRepositoryImpl implements AccountRepository {

  private final AccountJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByEmail(final String email) {
    return jpaRepository.existsByEmail(email);
  }

  @Override
  public boolean existsByUsername(final String username) {
    return jpaRepository.existsByUsername(username);
  }

  @Override
  public List<Account> findAll() {
    return jpaRepository.findAll().stream().map(Account.class::cast).toList();
  }

  @Override
  public Optional<Account> findByEmail(final String email) {
    return jpaRepository.findByEmail(email).map(account -> account);
  }

  @Override
  public Optional<Account> findById(final Integer id) {
    return jpaRepository.findById(id).map(account -> account);
  }

  @Override
  public Optional<Account> findByUsername(final String username) {
    return jpaRepository.findByUsername(username).map(account -> account);
  }

  @Override
  public Account save(final Account account) {
    return jpaRepository.save(toEntity(account));
  }

  private static AccountEntity toEntity(final Account account) {
    if (account instanceof final AccountEntity entity) {
      return entity;
    }
    final AccountEntity entity = new AccountEntity();
    entity.setId(account.getId());
    entity.setUsername(account.getUsername());
    entity.setPasswordHash(account.getPasswordHash());
    entity.setEmail(account.getEmail());
    entity.setAvatarUrl(account.getAvatarUrl());
    return entity;
  }
}
