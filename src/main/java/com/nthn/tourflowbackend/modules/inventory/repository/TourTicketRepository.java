package com.nthn.tourflowbackend.modules.inventory.repository;

import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TourTicketRepository {

  void deleteById(Integer id);

  List<TourTicket> findAllByAgencyId(Integer agencyId);

  List<TourTicket> findAllByDepartureId(Integer departureId);

  Optional<TourTicket> findById(Integer id);

  Optional<TourTicket> findByIdForUpdate(Integer id);

  /**
   * Searches active tickets using optional departure, agency, and name filters.
   */
  Page<TourTicket> search(
      Integer departureId, Integer agencyId, String name, Pageable pageable);

  TourTicket save(TourTicket ticket);
}
