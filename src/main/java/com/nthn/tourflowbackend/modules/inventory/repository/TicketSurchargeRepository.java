package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TicketSurchargeRepository {

  void deleteById(TicketSurchargeId id);

  /** Checks the composite key including soft-deleted rows. */
  boolean existsByIdIncludingDeleted(TicketSurchargeId id);

  List<TicketSurcharge> findAllBySurchargeId(Integer surchargeId);

  List<TicketSurcharge> findAllByTourTicketId(Integer tourTicketId);

  Optional<TicketSurcharge> findById(TicketSurchargeId id);

  /** Searches active links by optional ticket and surcharge identifiers. */
  Page<TicketSurcharge> search(
      Integer tourTicketId, Integer surchargeId, Pageable pageable);

  TicketSurcharge save(TicketSurcharge ticketSurcharge);
}
