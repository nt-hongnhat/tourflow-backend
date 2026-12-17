package com.nthn.tourflowbackend.modules.iam.repository.jpa;

import com.nthn.tourflowbackend.modules.iam.entity.PermissionEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionJpaRepository
    extends JpaRepository<PermissionEntity, Integer> {

  boolean existsByCode(String code);

  List<PermissionEntity> findAllByModule(String module);

  Optional<PermissionEntity> findByCode(String code);
}
