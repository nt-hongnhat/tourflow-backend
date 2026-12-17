package com.nthn.tourflowbackend.modules.iam.repository.jpa;

import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountJpaRepository
    extends JpaRepository<AccountEntity, Integer> {

  boolean existsByEmail(String email);

  boolean existsByUsername(String username);

  Optional<AccountEntity> findByEmail(String email);

  Optional<AccountEntity> findByUsername(String username);
}
