package com.nthn.tourflowbackend.modules.location.repository.jpa;

import com.nthn.tourflowbackend.modules.location.entity.PlaceEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PlaceJpaRepository
    extends JpaRepository<PlaceEntity, Integer> {

  /**
   * Checks whether a non-deleted itinerary belonging to an active tour
   * references the place.
   *
   * @param placeId place identifier
   * @return whether an active itinerary references the place
   */
  @Query(
      "SELECT CASE WHEN COUNT(destination.tour.id) > 0 THEN true ELSE false END "
          + "FROM TourDestinationEntity destination "
          + "WHERE destination.place.id = :placeId AND destination.tour.active = true")
  boolean existsByActiveTourDestination(@Param("placeId") Integer placeId);

  /**
   * Checks whether a non-deleted active tour references the place as its
   * departure or destination.
   *
   * @param placeId place identifier
   * @return whether an active tour references the place
   */
  @Query(
      "SELECT CASE WHEN COUNT(t.id) > 0 THEN true ELSE false END "
          + "FROM TourEntity t WHERE t.active = true AND "
          + "(t.departurePlace.id = :placeId OR t.destinationPlace.id = :placeId)")
  boolean existsByActiveTourReference(@Param("placeId") Integer placeId);

  boolean existsByDistrict_Id(Integer districtId);

  List<PlaceEntity> findAllByDistrict_Id(Integer districtId);

  @Query(
      "SELECT p FROM PlaceEntity p WHERE "
          + "(:districtId IS NULL OR p.district.id = :districtId) AND "
          + "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')))")
  Page<PlaceEntity> search(
      @Param("districtId") Integer districtId,
      @Param("name") String name,
      Pageable pageable);
}
