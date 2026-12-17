package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import java.util.List;
import java.util.Optional;

public interface TourDestinationRepository {

  void deleteById(TourDestinationId id);

  List<TourDestination> findAllByPlaceId(Integer placeId);

  List<TourDestination> findAllByTourIdOrderByVisitOrder(Integer tourId);

  Optional<TourDestination> findById(TourDestinationId id);

  TourDestination save(TourDestination tourDestination);
}
