package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.Category;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryRepository {

  void deleteById(Integer id);

  boolean existsBySlug(String slug);

  boolean existsBySlugAndIdNot(String slug, Integer id);

  List<Category> findAll();

  Optional<Category> findById(Integer id);

  Optional<Category> findBySlug(String slug);

  Category save(Category category);

  /** Searches active categories by optional name and slug fragments. */
  Page<Category> search(String name, String slug, Pageable pageable);
}
