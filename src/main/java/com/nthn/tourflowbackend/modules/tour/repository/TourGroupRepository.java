package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TourGroupRepository {

  void deleteById(Integer id);

  boolean existsBySlug(String slug);

  boolean existsBySlugAndIdNot(String slug, Integer id);

  List<TourGroup> findAll();

  List<TourGroup> findAllByCategoryId(Integer categoryId);

  Optional<TourGroup> findById(Integer id);

  Optional<TourGroup> findBySlug(String slug);

  TourGroup save(TourGroup tourGroup);

  /** Searches active groups by optional category, name, and slug filters. */
  Page<TourGroup> search(
      Integer categoryId, String name, String slug, Pageable pageable);
}
