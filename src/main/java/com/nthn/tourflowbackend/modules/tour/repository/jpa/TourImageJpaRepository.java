package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourImageEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourImageJpaRepository
    extends JpaRepository<TourImageEntity, Integer> {

  List<TourImageEntity> findAllByTour_IdOrderBySortOrderAsc(Integer tourId);
}
