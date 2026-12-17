package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourImage;
import java.util.List;
import java.util.Optional;

public interface TourImageRepository {

  void deleteById(Integer id);

  List<TourImage> findAllByTourIdOrderBySortOrder(Integer tourId);

  Optional<TourImage> findById(Integer id);

  TourImage save(TourImage tourImage);
}
