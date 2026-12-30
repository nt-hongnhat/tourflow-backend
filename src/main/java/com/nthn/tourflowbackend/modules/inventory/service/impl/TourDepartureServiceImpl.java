package com.nthn.tourflowbackend.modules.inventory.service.impl;

import com.nthn.tourflowbackend.common.constant.message.InventoryMessageCode;
import com.nthn.tourflowbackend.common.constant.message.TourMessageCode;
import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.TourDepartureEntity;
import com.nthn.tourflowbackend.modules.inventory.mapper.TourDepartureMapper;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import com.nthn.tourflowbackend.modules.inventory.service.TourDepartureService;
import com.nthn.tourflowbackend.modules.tour.model.Tour;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import java.time.LocalDate;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements departure lifecycle operations and validates tour references. */
@Slf4j
@Service
@RequiredArgsConstructor
public class TourDepartureServiceImpl implements TourDepartureService {

  private final TourDepartureMapper departureMapper;
  private final TourDepartureRepository departureRepository;
  private final BookingDetailRepository bookingDetailRepository;
  private final TourTicketRepository ticketRepository;
  private final TourRepository tourRepository;

  @Override
  @Transactional
  public TourDepartureResponse createDeparture(
      final TourDepartureCreateRequest request) {
    final TourDepartureEntity departure = departureMapper.toEntity(request);
    departure.setTour(requireActiveTour(request.tourId()));
    final TourDeparture saved = departureRepository.save(departure);
    log.info("Created TourDeparture id={}", saved.getId());
    return departureMapper.toResponse(saved);
  }

  @Override
  @Transactional
  public void deleteDeparture(final Integer id) {
    final TourDeparture departure = requireDeparture(id);
    if (!ticketRepository.findAllByDepartureId(id).isEmpty()) {
      throw new ConflictException(InventoryMessageCode.DEPARTURE_IN_USE);
    }
    departure.setDeleted(true);
    departureRepository.save(departure);
    log.info("Soft deleted TourDeparture id={}", id);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<TourDepartureResponse> getDepartures(
      final Integer tourId,
      final LocalDate departureDateFrom,
      final LocalDate departureDateTo,
      final String status,
      final Pageable pageable) {
    log.debug(
        "Searching departures tourId={} page={} size={}",
        tourId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return departureRepository
        .search(
            tourId,
            departureDateFrom,
            departureDateTo,
            normalizeFilter(status),
            pageable)
        .map(departureMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public TourDepartureResponse getDeparture(final Integer id) {
    return departureMapper.toResponse(requireDeparture(id));
  }

  @Override
  @Transactional
  public TourDepartureResponse updateDeparture(
      final Integer id, final TourDepartureUpdateRequest request) {
    final TourDeparture departure = requireDepartureForUpdate(id);
    final Tour tour = requireActiveTour(request.tourId());
    final long bookedSlots = countBookedSlots(id);
    if (request.maxSlot() < bookedSlots
        || request.availableSlot() > request.maxSlot() - bookedSlots) {
      throw new ConflictException(
          InventoryMessageCode.DEPARTURE_CAPACITY_BELOW_BOOKED);
    }
    if (!Objects.equals(departure.getTour().getId(), request.tourId())
        && !ticketRepository.findAllByDepartureId(id).isEmpty()) {
      throw new ConflictException(InventoryMessageCode.DEPARTURE_IN_USE);
    }
    final TourDepartureEntity entity = (TourDepartureEntity) departure;
    departureMapper.updateEntity(request, entity);
    entity.setTour(tour);
    final TourDeparture saved = departureRepository.save(entity);
    log.info("Updated TourDeparture id={}", saved.getId());
    return departureMapper.toResponse(saved);
  }

  /** Resolves a non-soft-deleted tour and rejects tours disabled from sale. */
  private @NonNull Tour requireActiveTour(final Integer tourId) {
    final Tour tour =
        tourRepository
            .findById(tourId)
            .orElseThrow(() ->
                new ResourceNotFoundException(TourMessageCode.TOUR_NOT_FOUND));
    if (!Boolean.TRUE.equals(tour.getActive())) {
      throw new InvalidStateException(TourMessageCode.TOUR_INACTIVE);
    }
    return tour;
  }

  /** Resolves an active departure or raises its localized not-found error. */
  private @NonNull TourDeparture requireDeparture(final Integer id) {
    return departureRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.DEPARTURE_NOT_FOUND));
  }

  /** Counts ticket quantities on non-cancelled bookings for capacity checks. */
  private long countBookedSlots(final Integer departureId) {
    return ticketRepository.findAllByDepartureId(departureId).stream()
        .flatMap(ticket ->
            bookingDetailRepository
                .findAllByTourTicketId(ticket.getId())
                .stream())
        .filter(detail ->
            null != detail.getBooking()
                && !"CANCELLED"
                    .equalsIgnoreCase(detail.getBooking().getPaymentStatus()))
        .mapToLong(BookingDetail::getQuantity)
        .sum();
  }

  /** Resolves an active departure under a write lock for inventory updates. */
  private @NonNull TourDeparture requireDepartureForUpdate(final Integer id) {
    return departureRepository
        .findByIdForUpdate(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.DEPARTURE_NOT_FOUND));
  }

  /** Converts a blank optional filter to {@code null}. */
  private static @Nullable String normalizeFilter(final String value) {
    return Objects.isNull(value) || value.isBlank() ? null : value.strip();
  }
}
