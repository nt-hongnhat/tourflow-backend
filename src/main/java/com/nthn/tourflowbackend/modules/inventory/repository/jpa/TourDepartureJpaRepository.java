package com.nthn.tourflowbackend.modules.inventory.repository.jpa;

import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import jakarta.persistence.LockModeType;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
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

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT d FROM TourDepartureEntity d WHERE d.id = :id")
  Optional<TourDepartureEntity> findByIdForUpdate(@Param("id") Integer id);
}
