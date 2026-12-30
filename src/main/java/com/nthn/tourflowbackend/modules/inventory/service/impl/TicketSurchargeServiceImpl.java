package com.nthn.tourflowbackend.modules.inventory.service.impl;

import com.nthn.tourflowbackend.common.constant.message.InventoryMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.TicketSurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.TicketSurchargeMapper;
import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.inventory.repository.SurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import com.nthn.tourflowbackend.modules.inventory.service.TicketSurchargeService;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements lifecycle operations for ticket-to-surcharge assignments. */
@Slf4j
@Service
@RequiredArgsConstructor
public class TicketSurchargeServiceImpl implements TicketSurchargeService {

  private final SurchargeRepository surchargeRepository;
  private final TourTicketRepository ticketRepository;
  private final TicketSurchargeMapper ticketSurchargeMapper;
  private final TicketSurchargeRepository ticketSurchargeRepository;

  @Override
  @Transactional
  public TicketSurchargeResponse createAssignment(
      final TicketSurchargeCreateRequest request) {
    final TourTicket ticket = requireTicket(request.tourTicketId());
    final Surcharge surcharge = requireSurcharge(request.surchargeId());
    final TicketSurchargeId id =
        new TicketSurchargeId(request.tourTicketId(), request.surchargeId());
    if (ticketSurchargeRepository.existsByIdIncludingDeleted(id)) {
      throw new ConflictException(
          InventoryMessageCode.TICKET_SURCHARGE_CONFLICT);
    }
    final TicketSurchargeEntity assignment =
        ticketSurchargeMapper.toEntity(request);
    assignment.setTourTicket(ticket);
    assignment.setSurcharge(surcharge);
    final TicketSurcharge saved = ticketSurchargeRepository.save(assignment);
    log.info(
        "Created TicketSurcharge tourTicketId={} surchargeId={}",
        request.tourTicketId(),
        request.surchargeId());
    return ticketSurchargeMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteAssignment(final TicketSurchargeId id) {
    final TicketSurcharge assignment = requireAssignment(id);
    assignment.setDeleted(true);
    ticketSurchargeRepository.save(assignment);
    log.info(
        "Soft deleted TicketSurcharge tourTicketId={} surchargeId={}",
        id.tourTicketId(),
        id.surchargeId());
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TicketSurchargeResponse> getAssignments(
      final Integer tourTicketId,
      final Integer surchargeId,
      final Pageable pageable) {
    log.debug(
        "Searching ticket surcharges tourTicketId={} surchargeId={} page={} size={}",
        tourTicketId,
        surchargeId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return ticketSurchargeRepository
        .search(tourTicketId, surchargeId, pageable)
        .map(ticketSurchargeMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public TicketSurchargeResponse getAssignment(final TicketSurchargeId id) {
    return ticketSurchargeMapper.toResponse(requireAssignment(id));
  }

  @Override
  @Transactional
  public TicketSurchargeResponse updateAssignment(
      final TicketSurchargeId id, final TicketSurchargeUpdateRequest request) {
    final TicketSurcharge current = requireAssignment(id);
    final TicketSurchargeId targetId =
        new TicketSurchargeId(request.tourTicketId(), request.surchargeId());
    if (Objects.equals(id, targetId)) {
      return ticketSurchargeMapper.toResponse(current);
    }
    final TourTicket ticket = requireTicket(request.tourTicketId());
    final Surcharge surcharge = requireSurcharge(request.surchargeId());
    if (ticketSurchargeRepository.existsByIdIncludingDeleted(targetId)) {
      throw new ConflictException(
          InventoryMessageCode.TICKET_SURCHARGE_CONFLICT);
    }
    current.setDeleted(true);
    ticketSurchargeRepository.save(current);
    final TicketSurchargeEntity moved =
        ticketSurchargeMapper.toEntity(
            new TicketSurchargeCreateRequest(
                request.tourTicketId(), request.surchargeId()));
    moved.setTourTicket(ticket);
    moved.setSurcharge(surcharge);
    final TicketSurcharge saved = ticketSurchargeRepository.save(moved);
    log.info(
        "Moved TicketSurcharge from tourTicketId={} surchargeId={} "
            + "to tourTicketId={} surchargeId={}",
        id.tourTicketId(),
        id.surchargeId(),
        targetId.tourTicketId(),
        targetId.surchargeId());
    return ticketSurchargeMapper.toResponse(saved);
  }

  /** Resolves an active assignment by its composite key. */
  private @NonNull TicketSurcharge requireAssignment(
      final TicketSurchargeId id) {
    return ticketSurchargeRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.TICKET_SURCHARGE_NOT_FOUND));
  }

  /** Resolves an active surcharge or raises its localized not-found error. */
  private @NonNull Surcharge requireSurcharge(final Integer id) {
    return surchargeRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.SURCHARGE_NOT_FOUND));
  }

  /** Resolves an active ticket or raises its localized not-found error. */
  private @NonNull TourTicket requireTicket(final Integer id) {
    return ticketRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.TICKET_NOT_FOUND));
  }
}
