package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import java.util.List;
import java.util.Optional;

public interface TourGroupRepository {

  void deleteById(Integer id);

  boolean existsBySlug(String slug);

  List<TourGroup> findAll();

  List<TourGroup> findAllByCategoryId(Integer categoryId);

  Optional<TourGroup> findById(Integer id);

  Optional<TourGroup> findBySlug(String slug);

  TourGroup save(TourGroup tourGroup);
}
