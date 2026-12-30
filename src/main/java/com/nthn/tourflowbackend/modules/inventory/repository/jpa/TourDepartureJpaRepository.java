package com.nthn.tourflowbackend.modules.inventory.repository.jpa;

import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import jakarta.persistence.LockModeType;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourDepartureJpaRepository
    extends JpaRepository<TourDepartureEntity, Integer> {

  List<TourDepartureEntity> findAllByTour_Id(Integer tourId);

  List<TourDepartureEntity>
      findAllByTour_IdAndDepartureDateGreaterThanEqualOrderByDepartureDateAsc(
          Integer tourId, LocalDate fromDate);

  @Query(
      "SELECT d FROM TourDepartureEntity d WHERE "
          + "(:tourId IS NULL OR d.tour.id = :tourId) AND "
          + "(:departureDateFrom IS NULL OR d.departureDate >= :departureDateFrom) AND "
          + "(:departureDateTo IS NULL OR d.departureDate <= :departureDateTo) AND "
          + "(:status IS NULL OR d.status = :status)")
  Page<TourDepartureEntity> search(
      @Param("tourId") Integer tourId,
      @Param("departureDateFrom") LocalDate departureDateFrom,
      @Param("departureDateTo") LocalDate departureDateTo,
      @Param("status") String status,
      Pageable pageable);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT d FROM TourDepartureEntity d WHERE d.id = :id")
  Optional<TourDepartureEntity> findByIdForUpdate(@Param("id") Integer id);
}
