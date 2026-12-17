package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.Tour;
import java.util.List;
import java.util.Optional;

public interface TourRepository {

  void deleteById(Integer id);

  List<Tour> findAll();

  List<Tour> findAllActive();

  List<Tour> findAllByTourGroupId(Integer tourGroupId);

  Optional<Tour> findById(Integer id);

  Tour save(Tour tour);
}
