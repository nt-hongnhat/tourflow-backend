package com.nthn.tourflowbackend.modules.inventory.repository.jpa;

import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourTicketJpaRepository
    extends JpaRepository<TourTicketEntity, Integer> {

  List<TourTicketEntity> findAllByAgency_Id(Integer agencyId);

  List<TourTicketEntity> findAllByDeparture_Id(Integer departureId);

  @Query(
      "SELECT t FROM TourTicketEntity t WHERE "
          + "(:departureId IS NULL OR t.departure.id = :departureId) AND "
          + "(:agencyId IS NULL OR t.agency.id = :agencyId) AND "
          + "(:name IS NULL OR LOWER(t.name) LIKE LOWER(CONCAT('%', :name, '%')))")
  Page<TourTicketEntity> search(
      @Param("departureId") Integer departureId,
      @Param("agencyId") Integer agencyId,
      @Param("name") String name,
      Pageable pageable);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT t FROM TourTicketEntity t WHERE t.id = :id")
  Optional<TourTicketEntity> findByIdForUpdate(@Param("id") Integer id);
}
