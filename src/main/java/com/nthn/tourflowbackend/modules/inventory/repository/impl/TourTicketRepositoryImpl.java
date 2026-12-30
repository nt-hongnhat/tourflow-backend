package com.nthn.tourflowbackend.modules.inventory.repository.impl;

import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.jpa.TourTicketJpaRepository;
import com.nthn.tourflowbackend.modules.profile.entity.AgencyEntity;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TourTicketRepositoryImpl implements TourTicketRepository {

  private final TourTicketJpaRepository jpaRepository;

  @Override
  public void deleteById(final Integer id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public List<TourTicket> findAllByAgencyId(final Integer agencyId) {
    return jpaRepository.findAllByAgency_Id(agencyId).stream()
        .map(t -> (TourTicket) t)
        .toList();
  }

  @Override
  public List<TourTicket> findAllByDepartureId(final Integer departureId) {
    return jpaRepository.findAllByDeparture_Id(departureId).stream()
        .map(t -> (TourTicket) t)
        .toList();
  }

  @Override
  public Optional<TourTicket> findById(final Integer id) {
    return jpaRepository.findById(id).map(t -> t);
  }

  @Override
  public Optional<TourTicket> findByIdForUpdate(final Integer id) {
    return jpaRepository.findByIdForUpdate(id).map(t -> t);
  }

  @Override
  public Page<TourTicket> search(
      final Integer departureId,
      final Integer agencyId,
      final String name,
      final Pageable pageable) {
    return jpaRepository
        .search(departureId, agencyId, name, pageable)
        .map(TourTicket.class::cast);
  }

  @Override
  public TourTicket save(final TourTicket ticket) {
    return jpaRepository.save(toEntity(ticket));
  }

  private static TourTicketEntity toEntity(final TourTicket ticket) {
    if (ticket instanceof final TourTicketEntity entity) {
      return entity;
    }
    final TourTicketEntity entity = new TourTicketEntity();
    entity.setId(ticket.getId());
    switch (ticket.getDeparture()) {
      case final TourDepartureEntity departure ->
          entity.setDeparture(departure);
      case null, default -> {}
    }
    if (ticket.getAgency() instanceof final AgencyEntity agency) {
      entity.setAgency(agency);
    }
    entity.setName(ticket.getName());
    entity.setPriceGroup(ticket.getPriceGroup());
    entity.setUnitPrice(ticket.getUnitPrice());
    entity.setQuantity(ticket.getQuantity());
    return entity;
  }
}
