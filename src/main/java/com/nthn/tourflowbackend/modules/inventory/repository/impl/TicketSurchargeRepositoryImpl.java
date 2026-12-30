package com.nthn.tourflowbackend.modules.inventory.repository.impl;

import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TicketSurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.jpa.TicketSurchargeJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TicketSurchargeRepositoryImpl
    implements TicketSurchargeRepository {

  private final TicketSurchargeJpaRepository jpaRepository;

  @Override
  public void deleteById(final TicketSurchargeId id) {
    jpaRepository.deleteById(id);
  }

  @Override
  public boolean existsByIdIncludingDeleted(final TicketSurchargeId id) {
    return jpaRepository.existsByIdIncludingDeleted(
        id.tourTicketId(), id.surchargeId());
  }

  @Override
  public List<TicketSurcharge> findAllBySurchargeId(final Integer surchargeId) {
    return jpaRepository.findAllBySurcharge_Id(surchargeId).stream()
        .map(ts -> (TicketSurcharge) ts)
        .toList();
  }

  @Override
  public List<TicketSurcharge> findAllByTourTicketId(
      final Integer tourTicketId) {
    return jpaRepository.findAllByTourTicket_Id(tourTicketId).stream()
        .map(ts -> (TicketSurcharge) ts)
        .toList();
  }

  @Override
  public Optional<TicketSurcharge> findById(final TicketSurchargeId id) {
    return jpaRepository.findById(id).map(ts -> ts);
  }

  @Override
  public Page<TicketSurcharge> search(
      final Integer tourTicketId,
      final Integer surchargeId,
      final Pageable pageable) {
    return jpaRepository
        .search(tourTicketId, surchargeId, pageable)
        .map(TicketSurcharge.class::cast);
  }

  @Override
  public TicketSurcharge save(final TicketSurcharge ticketSurcharge) {
    return jpaRepository.save(toEntity(ticketSurcharge));
  }

  private static TicketSurchargeEntity toEntity(final TicketSurcharge ts) {
    if (ts instanceof final TicketSurchargeEntity entity) {
      return entity;
    }
    final TicketSurchargeEntity entity = new TicketSurchargeEntity();
    entity.setId(ts.getId());
    switch (ts.getTourTicket()) {
      case final TourTicketEntity ticket -> entity.setTourTicket(ticket);
      case null, default -> {}
    }
    if (ts.getSurcharge() instanceof final SurchargeEntity surcharge) {
      entity.setSurcharge(surcharge);
    }
    return entity;
  }
}
