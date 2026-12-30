package com.nthn.tourflowbackend.modules.inventory.repository.jpa;

import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SurchargeJpaRepository
    extends JpaRepository<SurchargeEntity, Integer> {

  Optional<SurchargeEntity> findByName(String name);

  @Query(
      "SELECT s FROM SurchargeEntity s WHERE "
          + "(:name IS NULL OR LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%')))")
  Page<SurchargeEntity> search(@Param("name") String name, Pageable pageable);
}
