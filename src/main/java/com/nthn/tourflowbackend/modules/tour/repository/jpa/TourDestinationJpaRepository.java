package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourDestinationJpaRepository
    extends JpaRepository<TourDestinationEntity, TourDestinationId> {

  List<TourDestinationEntity> findAllByPlace_Id(Integer placeId);

  @Query(
      value =
          "SELECT EXISTS (SELECT 1 FROM tour_destination "
              + "WHERE tour_id = :tourId AND place_id = :placeId)",
      nativeQuery = true)
  boolean existsByIdIncludingDeleted(
      @Param("tourId") Integer tourId, @Param("placeId") Integer placeId);

  boolean existsByTour_IdAndVisitOrder(Integer tourId, Integer visitOrder);

  List<TourDestinationEntity> findAllByTour_IdOrderByVisitOrderAsc(
      Integer tourId);

  boolean existsByTour_IdAndVisitOrderAndIdNot(
      Integer tourId, Integer visitOrder, TourDestinationId id);

  @Query(
      "SELECT d FROM TourDestinationEntity d WHERE "
          + "(:tourId IS NULL OR d.tour.id = :tourId) AND "
          + "(:placeId IS NULL OR d.place.id = :placeId)")
  Page<TourDestinationEntity> search(
      @Param("tourId") Integer tourId,
      @Param("placeId") Integer placeId,
      Pageable pageable);
}
