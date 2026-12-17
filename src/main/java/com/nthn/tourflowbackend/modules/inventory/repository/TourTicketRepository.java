package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import java.util.List;
import java.util.Optional;

public interface TourTicketRepository {

  void deleteById(Integer id);

  List<TourTicket> findAllByAgencyId(Integer agencyId);

  List<TourTicket> findAllByDepartureId(Integer departureId);

  Optional<TourTicket> findById(Integer id);

  Optional<TourTicket> findByIdForUpdate(Integer id);

  TourTicket save(TourTicket ticket);
}
