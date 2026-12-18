package com.nthn.tourflowbackend.modules.location.repository.jpa;

import com.nthn.tourflowbackend.modules.location.entity.ProvinceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProvinceJpaRepository
    extends JpaRepository<ProvinceEntity, Integer> {

  boolean existsByNameIgnoreCase(String name);

  boolean existsByNameIgnoreCaseAndIdNot(String name, Integer id);

  @Query(
      "SELECT p FROM ProvinceEntity p WHERE (:name IS NULL OR "
          + "LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')))")
  Page<ProvinceEntity> search(@Param("name") String name, Pageable pageable);
}
