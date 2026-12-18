package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourJpaRepository extends JpaRepository<TourEntity, Integer> {

  List<TourEntity> findAllByActiveTrue();

  List<TourEntity> findAllByTourGroup_Id(Integer tourGroupId);

  @Query(
      "SELECT t FROM TourEntity t WHERE "
          + "(:tourGroupId IS NULL OR t.tourGroup.id = :tourGroupId) AND "
          + "(:departurePlaceId IS NULL OR t.departurePlace.id = :departurePlaceId) AND "
          + "(:destinationPlaceId IS NULL OR t.destinationPlace.id = :destinationPlaceId) AND "
          + "(:name IS NULL OR LOWER(t.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND "
          + "(:active IS NULL OR t.active = :active)")
  Page<TourEntity> search(
      @Param("tourGroupId") Integer tourGroupId,
      @Param("departurePlaceId") Integer departurePlaceId,
      @Param("destinationPlaceId") Integer destinationPlaceId,
      @Param("name") String name,
      @Param("active") Boolean active,
      Pageable pageable);
}
