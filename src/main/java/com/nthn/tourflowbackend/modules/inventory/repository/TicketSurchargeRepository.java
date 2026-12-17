package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import java.util.List;
import java.util.Optional;

public interface TicketSurchargeRepository {

  void deleteById(TicketSurchargeId id);

  List<TicketSurcharge> findAllBySurchargeId(Integer surchargeId);

  List<TicketSurcharge> findAllByTourTicketId(Integer tourTicketId);

  Optional<TicketSurcharge> findById(TicketSurchargeId id);

  TicketSurcharge save(TicketSurcharge ticketSurcharge);
}
