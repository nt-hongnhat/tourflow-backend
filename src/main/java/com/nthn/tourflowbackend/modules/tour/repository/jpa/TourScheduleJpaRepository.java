package com.nthn.tourflowbackend.modules.tour.repository.jpa;

import com.nthn.tourflowbackend.modules.tour.entity.TourScheduleEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourScheduleJpaRepository
    extends JpaRepository<TourScheduleEntity, Integer> {

  List<TourScheduleEntity> findAllByTour_IdOrderByDayNumberAsc(Integer tourId);

  boolean existsByTour_IdAndDayNumber(Integer tourId, Integer dayNumber);

  boolean existsByTour_IdAndDayNumberAndIdNot(
      Integer tourId, Integer dayNumber, Integer id);

  @Query(
      "SELECT s FROM TourScheduleEntity s WHERE "
          + "(:tourId IS NULL OR s.tour.id = :tourId) AND "
          + "(:dayNumber IS NULL OR s.dayNumber = :dayNumber)")
  Page<TourScheduleEntity> search(
      @Param("tourId") Integer tourId,
      @Param("dayNumber") Integer dayNumber,
      Pageable pageable);
}
