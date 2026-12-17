package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourDestinationJpaRepository
    extends JpaRepository<TourDestinationEntity, TourDestinationId> {

  List<TourDestinationEntity> findAllByPlace_Id(Integer placeId);

  List<TourDestinationEntity> findAllByTour_IdOrderByVisitOrderAsc(
      Integer tourId);
}
