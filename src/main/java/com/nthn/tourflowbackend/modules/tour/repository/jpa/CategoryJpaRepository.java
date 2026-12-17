package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.CategoryEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryJpaRepository
    extends JpaRepository<CategoryEntity, Integer> {

  boolean existsBySlug(String slug);

  Optional<CategoryEntity> findBySlug(String slug);
}
