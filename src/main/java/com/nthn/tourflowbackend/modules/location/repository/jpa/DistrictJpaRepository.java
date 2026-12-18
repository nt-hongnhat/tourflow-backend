package com.nthn.tourflowbackend.modules.location.repository.jpa;

import com.nthn.tourflowbackend.modules.location.entity.DistrictEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DistrictJpaRepository
    extends JpaRepository<DistrictEntity, Integer> {

  boolean existsByProvince_Id(Integer provinceId);

  boolean existsByProvince_IdAndNameIgnoreCase(Integer provinceId, String name);

  boolean existsByProvince_IdAndNameIgnoreCaseAndIdNot(
      Integer provinceId, String name, Integer id);

  List<DistrictEntity> findAllByProvince_Id(Integer provinceId);

  @Query(
      "SELECT d FROM DistrictEntity d WHERE "
          + "(:provinceId IS NULL OR d.province.id = :provinceId) AND "
          + "(:name IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%')))")
  Page<DistrictEntity> search(
      @Param("provinceId") Integer provinceId,
      @Param("name") String name,
      Pageable pageable);
}
