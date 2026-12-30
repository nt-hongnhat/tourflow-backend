package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TourDepartureRepository {

  List<TourDeparture> findAllByTourId(Integer tourId);

  Optional<TourDeparture> findById(Integer id);

  Optional<TourDeparture> findByIdForUpdate(Integer id);

  List<TourDeparture> findUpcomingByTourId(Integer tourId, LocalDate fromDate);

  /**
   * Searches active departures using optional tour, date, and status filters.
   */
  Page<TourDeparture> search(
      Integer tourId,
      LocalDate departureDateFrom,
      LocalDate departureDateTo,
      String status,
      Pageable pageable);

  TourDeparture save(TourDeparture departure);
}
