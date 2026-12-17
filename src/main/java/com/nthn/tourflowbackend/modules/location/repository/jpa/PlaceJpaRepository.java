package com.nthn.tourflowbackend.modules.location.repository.jpa;

import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaceJpaRepository
    extends JpaRepository<PlaceEntity, Integer> {

  List<PlaceEntity> findAllByDistrict_Id(Integer districtId);
}
