package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.Tour;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TourRepository {

  void deleteById(Integer id);

  List<Tour> findAll();

  List<Tour> findAllActive();

  List<Tour> findAllByTourGroupId(Integer tourGroupId);

  Optional<Tour> findById(Integer id);

  Tour save(Tour tour);

  /** Searches active records using optional tour catalog filters. */
  Page<Tour> search(
      Integer tourGroupId,
      Integer departurePlaceId,
      Integer destinationPlaceId,
      String name,
      Boolean active,
      Pageable pageable);
}
