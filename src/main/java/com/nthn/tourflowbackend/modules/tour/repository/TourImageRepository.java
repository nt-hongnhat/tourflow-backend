package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourImage;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TourImageRepository {

  void deleteById(Integer id);

  boolean existsByTourIdAndSortOrder(Integer tourId, Integer sortOrder);

  boolean existsByTourIdAndSortOrderAndIdNot(
      Integer tourId, Integer sortOrder, Integer id);

  List<TourImage> findAllByTourIdOrderBySortOrder(Integer tourId);

  Optional<TourImage> findById(Integer id);

  TourImage save(TourImage tourImage);

  /** Searches active images by optional tour identifier. */
  Page<TourImage> search(Integer tourId, Pageable pageable);
}
