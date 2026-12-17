package com.nthn.tourflowbackend.modules.inventory.repository.jpa;

import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SurchargeJpaRepository
    extends JpaRepository<SurchargeEntity, Integer> {

  Optional<SurchargeEntity> findByName(String name);
}
