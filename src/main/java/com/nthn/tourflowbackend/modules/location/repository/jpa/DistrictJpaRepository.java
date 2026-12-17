package com.nthn.tourflowbackend.modules.location.repository.jpa;

import com.nthn.tourflowbackend.modules.location.entity.DistrictEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistrictJpaRepository
    extends JpaRepository<DistrictEntity, Integer> {

  List<DistrictEntity> findAllByProvince_Id(Integer provinceId);
}
