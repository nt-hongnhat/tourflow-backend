package com.nthn.tourflowbackend.modules.inventory.service.impl;

import com.nthn.tourflowbackend.common.constant.message.InventoryMessageCode;
import com.nthn.tourflowbackend.common.constant.message.ProfileMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.TourTicketMapper;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import com.nthn.tourflowbackend.modules.inventory.service.TourTicketService;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import com.nthn.tourflowbackend.modules.profile.repository.AgencyRepository;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements ticket lifecycle operations and validates linked inventory. */
@Slf4j
@Service
@RequiredArgsConstructor
public class TourTicketServiceImpl implements TourTicketService {

  private final AgencyRepository agencyRepository;
  private final BookingDetailRepository bookingDetailRepository;
  private final TourDepartureRepository departureRepository;
  private final TourTicketMapper ticketMapper;
  private final TourTicketRepository ticketRepository;
  private final TicketSurchargeRepository ticketSurchargeRepository;

  @Override
  @Transactional
  public TourTicketResponse createTicket(
      final TourTicketCreateRequest request) {
    final TourTicketEntity ticket = ticketMapper.toEntity(request);
    ticket.setDeparture(requireDeparture(request.departureId()));
    ticket.setAgency(requireActiveAgency(request.agencyId()));
    final TourTicket saved = ticketRepository.save(ticket);
    log.info("Created TourTicket id={}", saved.getId());
    return ticketMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteTicket(final Integer id) {
    final TourTicket ticket = requireTicketForUpdate(id);
    if (bookingDetailRepository.findAllByTourTicketId(id).stream()
            .anyMatch(TourTicketServiceImpl::isReservedBookingDetail)
        || !ticketSurchargeRepository.findAllByTourTicketId(id).isEmpty()) {
      throw new ConflictException(InventoryMessageCode.TICKET_IN_USE);
    }
    ticket.setDeleted(true);
    ticketRepository.save(ticket);
    log.info("Soft deleted TourTicket id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TourTicketResponse> getTickets(
      final Integer departureId,
      final Integer agencyId,
      final String name,
      final Pageable pageable) {
    log.debug(
        "Searching tickets departureId={} agencyId={} page={} size={}",
        departureId,
        agencyId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return ticketRepository
        .search(departureId, agencyId, normalizeFilter(name), pageable)
        .map(ticketMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public TourTicketResponse getTicket(final Integer id) {
    return ticketMapper.toResponse(requireTicket(id));
  }

  @Override
  @Transactional
  public TourTicketResponse updateTicket(
      final Integer id, final TourTicketUpdateRequest request) {
    final TourTicket ticket = requireTicketForUpdate(id);
    final TourDeparture departure = requireDeparture(request.departureId());
    final Agency agency = requireActiveAgency(request.agencyId());
    final List<BookingDetail> bookings =
        bookingDetailRepository.findAllByTourTicketId(id).stream()
            .filter(TourTicketServiceImpl::isReservedBookingDetail)
            .toList();
    if ((!Objects.equals(ticket.getDeparture().getId(), request.departureId())
            || !Objects.equals(ticket.getAgency().getId(), request.agencyId()))
        && !bookings.isEmpty()) {
      throw new ConflictException(InventoryMessageCode.TICKET_IN_USE);
    }
    final long bookedQuantity =
        bookings.stream().mapToLong(BookingDetail::getQuantity).sum();
    if (request.quantity() < bookedQuantity) {
      throw new ConflictException(
          InventoryMessageCode.TICKET_QUANTITY_BELOW_BOOKED);
    }
    final TourTicketEntity entity = (TourTicketEntity) ticket;
    ticketMapper.updateEntity(request, entity);
    entity.setDeparture(departure);
    entity.setAgency(agency);
    final TourTicket saved = ticketRepository.save(entity);
    log.info("Updated TourTicket id={}", saved.getId());
    return ticketMapper.toResponse(saved);
  }

  /**
   * Resolves an active agency and rejects agencies disabled for distribution.
   */
  private @NonNull Agency requireActiveAgency(final Integer agencyId) {
    final Agency agency =
        agencyRepository
            .findById(agencyId)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    ProfileMessageCode.AGENCY_NOT_FOUND));
    if (!Boolean.TRUE.equals(agency.getActive())) {
      throw new InvalidStateException(ProfileMessageCode.AGENCY_INACTIVE);
    }
    return agency;
  }

  /** Resolves an active departure or raises its localized not-found error. */
  private @NonNull TourDeparture requireDeparture(final Integer departureId) {
    return departureRepository
        .findById(departureId)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.DEPARTURE_NOT_FOUND));
  }

  /** Resolves an active ticket or raises its localized not-found error. */
  private @NonNull TourTicket requireTicket(final Integer id) {
    return ticketRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.TICKET_NOT_FOUND));
  }

  /** Resolves an active ticket under a write lock for inventory mutations. */
  private @NonNull TourTicket requireTicketForUpdate(final Integer id) {
    return ticketRepository
        .findByIdForUpdate(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.TICKET_NOT_FOUND));
  }

  /** Converts a blank optional filter to {@code null}. */
  private static @Nullable String normalizeFilter(final String value) {
    return Objects.isNull(value) || value.isBlank() ? null : value.strip();
  }

  /** Excludes cancelled bookings from active ticket usage checks. */
  private static boolean isReservedBookingDetail(final BookingDetail detail) {
    return null != detail.getBooking()
        && !"CANCELLED"
            .equalsIgnoreCase(detail.getBooking().getPaymentStatus());
  }
}
