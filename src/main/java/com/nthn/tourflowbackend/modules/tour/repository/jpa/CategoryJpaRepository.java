package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.CategoryEntity;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryJpaRepository
    extends JpaRepository<CategoryEntity, Integer> {

  boolean existsBySlug(String slug);

  boolean existsBySlugAndIdNot(String slug, Integer id);

  Optional<CategoryEntity> findBySlug(String slug);

  @Query(
      "SELECT c FROM CategoryEntity c WHERE "
          + "(:name IS NULL OR LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND "
          + "(:slug IS NULL OR LOWER(c.slug) LIKE LOWER(CONCAT('%', :slug, '%')))")
  Page<CategoryEntity> search(
      @Param("name") String name,
      @Param("slug") String slug,
      Pageable pageable);
}
