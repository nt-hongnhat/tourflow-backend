package com.nthn.tourflowbackend.modules.iam.repository;

import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.util.List;
import java.util.Optional;

public interface AccountRepository {

  void deleteById(Integer id);

  boolean existsByEmail(String email);

  boolean existsByUsername(String username);

  List<Account> findAll();

  Optional<Account> findByEmail(String email);

  Optional<Account> findById(Integer id);

  Optional<Account> findByUsername(String username);

  Account save(Account account);
}
