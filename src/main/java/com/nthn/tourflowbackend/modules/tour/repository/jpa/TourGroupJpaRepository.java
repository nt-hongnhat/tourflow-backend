package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourGroupEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourGroupJpaRepository
    extends JpaRepository<TourGroupEntity, Integer> {

  boolean existsBySlug(String slug);

  boolean existsBySlugAndIdNot(String slug, Integer id);

  List<TourGroupEntity> findAllByCategory_Id(Integer categoryId);

  Optional<TourGroupEntity> findBySlug(String slug);

  @Query(
      "SELECT g FROM TourGroupEntity g WHERE "
          + "(:categoryId IS NULL OR g.category.id = :categoryId) AND "
          + "(:name IS NULL OR LOWER(g.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND "
          + "(:slug IS NULL OR LOWER(g.slug) LIKE LOWER(CONCAT('%', :slug, '%')))")
  Page<TourGroupEntity> search(
      @Param("categoryId") Integer categoryId,
      @Param("name") String name,
      @Param("slug") String slug,
      Pageable pageable);
}
