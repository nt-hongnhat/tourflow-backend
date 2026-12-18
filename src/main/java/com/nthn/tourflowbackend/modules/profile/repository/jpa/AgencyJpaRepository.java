package com.nthn.tourflowbackend.modules.profile.repository.jpa;

import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AgencyJpaRepository
    extends JpaRepository<AgencyEntity, Integer> {

  List<AgencyEntity> findAllByActiveTrue();

  boolean existsByPhone(String phone);

  boolean existsByPhoneAndIdNot(String phone, Integer id);

  @Query(
      "SELECT a FROM AgencyEntity a WHERE "
          + "(:name IS NULL OR LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND "
          + "(:phone IS NULL OR a.phone = :phone) AND "
          + "(:active IS NULL OR a.active = :active)")
  Page<AgencyEntity> search(
      @Param("name") String name,
      @Param("phone") String phone,
      @Param("active") Boolean active,
      Pageable pageable);
}
