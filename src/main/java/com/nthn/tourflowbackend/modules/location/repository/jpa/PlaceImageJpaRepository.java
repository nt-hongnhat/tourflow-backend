package com.nthn.tourflowbackend.modules.location.repository.jpa;

import com.nthn.tourflowbackend.modules.location.entity.PlaceImageEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaceImageJpaRepository
    extends JpaRepository<PlaceImageEntity, Integer> {

  List<PlaceImageEntity> findAllByPlace_IdOrderBySortOrderAsc(Integer placeId);
}
