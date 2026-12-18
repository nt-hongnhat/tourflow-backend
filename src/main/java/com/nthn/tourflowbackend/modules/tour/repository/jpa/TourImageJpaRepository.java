package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourImageEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourImageJpaRepository
    extends JpaRepository<TourImageEntity, Integer> {

  List<TourImageEntity> findAllByTour_IdOrderBySortOrderAsc(Integer tourId);

  boolean existsByTour_IdAndSortOrder(Integer tourId, Integer sortOrder);

  boolean existsByTour_IdAndSortOrderAndIdNot(
      Integer tourId, Integer sortOrder, Integer id);

  @Query(
      "SELECT i FROM TourImageEntity i WHERE "
          + "(:tourId IS NULL OR i.tour.id = :tourId)")
  Page<TourImageEntity> search(
      @Param("tourId") Integer tourId, Pageable pageable);
}
