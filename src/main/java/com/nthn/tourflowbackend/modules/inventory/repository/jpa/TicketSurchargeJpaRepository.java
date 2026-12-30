package com.nthn.tourflowbackend.modules.inventory.repository.jpa;

import com.nthn.tourflowbackend.modules.inventory.entity.TicketSurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TicketSurchargeJpaRepository
    extends JpaRepository<TicketSurchargeEntity, TicketSurchargeId> {

  List<TicketSurchargeEntity> findAllBySurcharge_Id(Integer surchargeId);

  List<TicketSurchargeEntity> findAllByTourTicket_Id(Integer tourTicketId);

  @Query(
      value =
          "SELECT EXISTS (SELECT 1 FROM ticket_surcharge "
              + "WHERE tour_ticket_id = :tourTicketId AND surcharge_id = :surchargeId)",
      nativeQuery = true)
  boolean existsByIdIncludingDeleted(
      @Param("tourTicketId") Integer tourTicketId,
      @Param("surchargeId") Integer surchargeId);

  @Query(
      "SELECT ts FROM TicketSurchargeEntity ts WHERE "
          + "(:tourTicketId IS NULL OR ts.tourTicket.id = :tourTicketId) AND "
          + "(:surchargeId IS NULL OR ts.surcharge.id = :surchargeId)")
  Page<TicketSurchargeEntity> search(
      @Param("tourTicketId") Integer tourTicketId,
      @Param("surchargeId") Integer surchargeId,
      Pageable pageable);
}
