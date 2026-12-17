package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TourDepartureRepository {

  List<TourDeparture> findAllByTourId(Integer tourId);

  Optional<TourDeparture> findById(Integer id);

  Optional<TourDeparture> findByIdForUpdate(Integer id);

  List<TourDeparture> findUpcomingByTourId(Integer tourId, LocalDate fromDate);

  TourDeparture save(TourDeparture departure);
}
