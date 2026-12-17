package com.nthn.tourflowbackend.modules.iam.repository.jpa;

import com.nthn.tourflowbackend.modules.iam.entity.RoleEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, Integer> {

  boolean existsByCode(String code);

  Optional<RoleEntity> findByCode(String code);
}
