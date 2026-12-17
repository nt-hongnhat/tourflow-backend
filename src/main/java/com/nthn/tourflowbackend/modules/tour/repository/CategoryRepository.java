package com.nthn.tourflowbackend.modules.tour.repository;

import com.nthn.tourflowbackend.modules.tour.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryRepository {

  void deleteById(Integer id);

  boolean existsBySlug(String slug);

  List<Category> findAll();

  Optional<Category> findById(Integer id);

  Optional<Category> findBySlug(String slug);

  Category save(Category category);
}
