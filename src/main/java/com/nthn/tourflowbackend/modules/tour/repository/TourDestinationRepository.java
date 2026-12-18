package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourDestination;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TourDestinationRepository {

  void deleteById(TourDestinationId id);

  /** Checks the primary key even when its row has already been soft deleted. */
  boolean existsByIdIncludingDeleted(TourDestinationId id);

  boolean existsByTourIdAndVisitOrder(Integer tourId, Integer visitOrder);

  boolean existsByTourIdAndVisitOrderAndIdNot(
      Integer tourId, Integer visitOrder, TourDestinationId id);

  List<TourDestination> findAllByPlaceId(Integer placeId);

  List<TourDestination> findAllByTourIdOrderByVisitOrder(Integer tourId);

  Optional<TourDestination> findById(TourDestinationId id);

  TourDestination save(TourDestination tourDestination);

  /** Searches active tour destinations by optional parent identifiers. */
  Page<TourDestination> search(
      Integer tourId, Integer placeId, Pageable pageable);
}
