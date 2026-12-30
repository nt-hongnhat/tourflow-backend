package com.nthn.tourflowbackend.modules.booking.service.impl;

import com.nthn.tourflowbackend.common.constant.message.BookingMessageCode;
import com.nthn.tourflowbackend.common.constant.message.InventoryMessageCode;
import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.InsufficientInventoryException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailUpdateRequest;
import com.nthn.tourflowbackend.modules.booking.entity.BookingDetailEntity;
import com.nthn.tourflowbackend.modules.booking.mapper.BookingDetailMapper;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.booking.repository.BookingRepository;
import com.nthn.tourflowbackend.modules.booking.service.BookingDetailService;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.inventory.repository.TicketSurchargeRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourTicketRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implements booking-line operations and locks related inventory during
 * changes.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BookingDetailServiceImpl implements BookingDetailService {

  private static final String CANCELLED_STATUS = "CANCELLED";
  private static final String OPEN_DEPARTURE_STATUS = "OPEN";
  private static final String PENDING_STATUS = "PENDING";
  private final BookingRepository bookingRepository;
  private final TourDepartureRepository departureRepository;
  private final BookingDetailMapper detailMapper;
  private final BookingDetailRepository detailRepository;
  private final TourTicketRepository ticketRepository;
  private final TicketSurchargeRepository ticketSurchargeRepository;

  /** {@inheritDoc} */
  @Override
  @Transactional
  public BookingDetailResponse createDetail(
      final Integer bookingId,
      final BookingDetailCreateRequest request,
      final Integer actorAccountId) {
    final Booking booking = requireBookingForUpdate(bookingId);
    ensureOwner(booking, actorAccountId);
    ensurePending(booking);
    return detailMapper.toResponse(
        createDetails(booking, List.of(request)).getFirst());
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public List<BookingDetail> createDetails(
      final Booking booking, final List<BookingDetailCreateRequest> requests) {
    if (requests.isEmpty()) {
      throw new InvalidStateException(
          BookingMessageCode.EMPTY_ITEMS, HttpStatus.BAD_REQUEST);
    }
    ensurePending(booking);

    final Map<Integer, Integer> quantitiesByTicket = new TreeMap<>();
    requests.forEach(request ->
        quantitiesByTicket.merge(
            request.tourTicketId(), request.quantity(), Integer::sum));
    final Map<Integer, TourTicket> tickets =
        lockAndValidateTickets(quantitiesByTicket, null);
    reserveDepartureSlots(tickets, quantitiesByTicket);

    final List<BookingDetail> details = new ArrayList<>(requests.size());
    for (final BookingDetailCreateRequest request : requests) {
      final TourTicket ticket = tickets.get(request.tourTicketId());
      final BookingDetailEntity detail = detailMapper.toEntity(request);
      detail.setBooking(booking);
      detail.setTourTicket(ticket);
      detail.setUnitPrice(ticket.getUnitPrice());
      detail.setSurchargeAmount(calculateSurcharge(ticket, request.quantity()));
      details.add(detail);
    }
    final List<BookingDetail> saved = detailRepository.saveAll(details);
    log.info(
        "Created {} BookingDetail records for Booking id={}",
        saved.size(),
        booking.getId());
    return saved;
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void deleteDetail(
      final Integer id, final Integer actorAccountId, final boolean deleteAll) {
    final BookingDetailEntity detail = (BookingDetailEntity) requireDetail(id);
    final Booking booking = detail.getBooking();
    requireBookingForUpdate(booking.getId());
    ensureOwnerOrReader(booking, actorAccountId, deleteAll);
    ensurePending(booking);
    final List<BookingDetail> bookingDetails =
        detailRepository.findAllByBookingId(booking.getId());
    if (1 >= bookingDetails.size()) {
      throw new InvalidStateException(BookingMessageCode.EMPTY_ITEMS);
    }
    releaseSlots(List.of(detail));
    detail.setDeleted(true);
    detailRepository.save(detail);
    log.info("Soft-deleted BookingDetail id={}", id);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public BookingDetailResponse getDetail(
      final Integer id, final Integer actorAccountId, final boolean readAll) {
    final BookingDetail detail = requireDetail(id);
    ensureOwnerOrReader(detail.getBooking(), actorAccountId, readAll);
    return detailMapper.toResponse(detail);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Page<BookingDetailResponse> getDetails(
      final Integer bookingId,
      final Integer actorAccountId,
      final boolean readAll,
      final Pageable pageable) {
    final Booking booking = requireBooking(bookingId);
    ensureOwnerOrReader(booking, actorAccountId, readAll);
    return detailRepository
        .findPageByBookingId(bookingId, pageable)
        .map(detailMapper::toResponse);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void releaseReservedSlots(final Integer bookingId) {
    releaseSlots(detailRepository.findAllByBookingId(bookingId));
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void softDeleteBookingDetails(final Booking booking) {
    final List<BookingDetail> details =
        detailRepository.findAllByBookingId(booking.getId());
    if (!isCancelled(booking.getPaymentStatus())) {
      releaseSlots(details);
    }
    details.forEach(detail -> detail.setDeleted(true));
    if (!details.isEmpty()) {
      detailRepository.saveAll(details);
    }
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public BookingDetailResponse updateDetail(
      final Integer id, final BookingDetailUpdateRequest request) {
    final BookingDetailEntity detail = (BookingDetailEntity) requireDetail(id);
    requireBookingForUpdate(detail.getBooking().getId());
    ensurePending(detail.getBooking());

    final Map<Integer, Integer> required =
        Map.of(request.tourTicketId(), request.quantity());
    final Map<Integer, TourTicket> tickets =
        lockAndValidateTickets(required, id);
    adjustDepartureSlots(
        detail, tickets.get(request.tourTicketId()), request.quantity());

    final TourTicket ticket = tickets.get(request.tourTicketId());
    detail.setTourTicket(ticket);
    detail.setQuantity(request.quantity());
    detail.setUnitPrice(ticket.getUnitPrice());
    detail.setSurchargeAmount(calculateSurcharge(ticket, request.quantity()));
    final BookingDetail saved = detailRepository.save(detail);
    log.info("Updated BookingDetail id={}", id);
    return detailMapper.toResponse(saved);
  }

  /**
   * Applies a ticket or quantity replacement while preserving departure
   * capacity.
   */
  private void adjustDepartureSlots(
      final BookingDetail detail,
      final TourTicket newTicket,
      final Integer newQuantity) {
    final Integer oldDepartureId =
        detail.getTourTicket().getDeparture().getId();
    final Integer newDepartureId = newTicket.getDeparture().getId();
    final Map<Integer, Integer> releases = new TreeMap<>();
    releases.put(oldDepartureId, detail.getQuantity());
    final Map<Integer, Integer> demands = new TreeMap<>();
    demands.put(newDepartureId, newQuantity);
    final Map<Integer, TourDeparture> departures = new TreeMap<>();
    for (final Integer departureId : union(releases, demands)) {
      departures.put(departureId, requireDepartureForUpdate(departureId));
    }

    for (final Integer departureId : departures.keySet()) {
      final TourDeparture departure = departures.get(departureId);
      final int release = releases.getOrDefault(departureId, 0);
      final int demand = demands.getOrDefault(departureId, 0);
      if (0 < demand) {
        ensureOpen(departure);
        if (departure.getAvailableSlot() + release < demand) {
          throw new InsufficientInventoryException(
              InventoryMessageCode.INSUFFICIENT_SLOTS);
        }
      }
      departure.setAvailableSlot(
          departure.getAvailableSlot() + release - demand);
      departureRepository.save(departure);
    }
  }

  /** Sums the ticket's active surcharges for the requested quantity. */
  private BigDecimal calculateSurcharge(
      final TourTicket ticket, final Integer quantity) {
    final BigDecimal perTicketSurcharge =
        ticketSurchargeRepository.findAllByTourTicketId(ticket.getId()).stream()
            .map(TicketSurcharge::getSurcharge)
            .map(surcharge -> surcharge.getValue())
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    return perTicketSurcharge.multiply(BigDecimal.valueOf(quantity));
  }

  /**
   * Locks requested tickets in identifier order and validates remaining
   * capacity.
   */
  private @NonNull Map<Integer, TourTicket> lockAndValidateTickets(
      final Map<Integer, Integer> requested, final Integer excludedDetailId) {
    final Map<Integer, TourTicket> tickets = new TreeMap<>();
    for (final Map.Entry<Integer, Integer> entry : requested.entrySet()) {
      final TourTicket ticket =
          ticketRepository
              .findByIdForUpdate(entry.getKey())
              .orElseThrow(() ->
                  new ResourceNotFoundException(
                      InventoryMessageCode.TICKET_NOT_FOUND));
      final long alreadyBooked =
          detailRepository.findAllByTourTicketId(entry.getKey()).stream()
              .filter(
                  detail -> !Objects.equals(detail.getId(), excludedDetailId))
              .filter(detail -> isReserved(detail.getBooking()))
              .mapToLong(BookingDetail::getQuantity)
              .sum();
      if (alreadyBooked + entry.getValue() > ticket.getQuantity()) {
        throw new InsufficientInventoryException(
            InventoryMessageCode.INSUFFICIENT_TICKETS);
      }
      tickets.put(entry.getKey(), ticket);
    }
    return tickets;
  }

  /** Restores capacity for the supplied active detail rows. */
  private void releaseSlots(final List<BookingDetail> details) {
    final Map<Integer, Integer> quantitiesByDeparture = new TreeMap<>();
    details.forEach(detail ->
        quantitiesByDeparture.merge(
            detail.getTourTicket().getDeparture().getId(),
            detail.getQuantity(),
            Integer::sum));
    for (final Map.Entry<Integer, Integer> entry :
        quantitiesByDeparture.entrySet()) {
      final TourDeparture departure = requireDepartureForUpdate(entry.getKey());
      departure.setAvailableSlot(
          departure.getAvailableSlot() + entry.getValue());
      departureRepository.save(departure);
    }
  }

  /** Resolves an active booking or raises the localized not-found error. */
  private @NonNull Booking requireBooking(final Integer id) {
    return bookingRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                BookingMessageCode.BOOKING_NOT_FOUND));
  }

  /** Resolves a booking under a write lock for detail mutations. */
  private @NonNull Booking requireBookingForUpdate(final Integer id) {
    return bookingRepository
        .findByIdForUpdate(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                BookingMessageCode.BOOKING_NOT_FOUND));
  }

  /**
   * Resolves a departure under a write lock or raises its localized not-found
   * error.
   */
  private @NonNull TourDeparture requireDepartureForUpdate(final Integer id) {
    return departureRepository
        .findByIdForUpdate(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                InventoryMessageCode.DEPARTURE_NOT_FOUND));
  }

  /**
   * Resolves an active booking detail or raises the localized not-found error.
   */
  private @NonNull BookingDetail requireDetail(final Integer id) {
    return detailRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                BookingMessageCode.BOOKING_DETAIL_NOT_FOUND));
  }

  /** Checks and decrements departure capacity using pessimistic row locks. */
  private void reserveDepartureSlots(
      final Map<Integer, TourTicket> tickets,
      final Map<Integer, Integer> quantitiesByTicket) {
    final Map<Integer, Integer> quantitiesByDeparture = new TreeMap<>();
    quantitiesByTicket.forEach((ticketId, quantity) ->
        quantitiesByDeparture.merge(
            tickets.get(ticketId).getDeparture().getId(),
            quantity,
            Integer::sum));
    for (final Map.Entry<Integer, Integer> entry :
        quantitiesByDeparture.entrySet()) {
      final TourDeparture departure = requireDepartureForUpdate(entry.getKey());
      ensureOpen(departure);
      if (departure.getAvailableSlot() < entry.getValue()) {
        throw new InsufficientInventoryException(
            InventoryMessageCode.INSUFFICIENT_SLOTS);
      }
      departure.setAvailableSlot(
          departure.getAvailableSlot() - entry.getValue());
      departureRepository.save(departure);
    }
  }

  /** Rejects departures that do not currently accept reservations. */
  private static void ensureOpen(final TourDeparture departure) {
    if (!OPEN_DEPARTURE_STATUS.equalsIgnoreCase(departure.getStatus())) {
      throw new InvalidStateException(
          InventoryMessageCode.DEPARTURE_NOT_OPEN, HttpStatus.BAD_REQUEST);
    }
  }

  /** Rejects access when the booking's customer belongs to another account. */
  private static void ensureOwner(
      final Booking booking, final Integer actorAccountId) {
    if (null == booking.getCustomer().getAccount()
        || !Objects.equals(
            booking.getCustomer().getAccount().getId(), actorAccountId)) {
      throw new ForbiddenOperationException(
          BookingMessageCode.NOT_BOOKING_OWNER);
    }
  }

  /** Checks ownership unless the caller has a booking-wide authority. */
  private static void ensureOwnerOrReader(
      final Booking booking,
      final Integer actorAccountId,
      final boolean readAll) {
    if (!readAll) {
      ensureOwner(booking, actorAccountId);
    }
  }

  /** Restricts changes to bookings that have not left their pending state. */
  private static void ensurePending(final Booking booking) {
    if (!PENDING_STATUS.equalsIgnoreCase(booking.getPaymentStatus())) {
      throw new InvalidStateException(
          BookingMessageCode.INVALID_STATUS_TRANSITION, HttpStatus.CONFLICT);
    }
  }

  private static boolean isCancelled(final String status) {
    return CANCELLED_STATUS.equalsIgnoreCase(status);
  }

  /** Returns true while a booking still consumes reserved ticket capacity. */
  private static boolean isReserved(final Booking booking) {
    return !isCancelled(booking.getPaymentStatus());
  }

  /**
   * Returns the sorted union of keys from the two departure adjustment maps.
   */
  private static List<Integer> union(
      final Map<Integer, Integer> first, final Map<Integer, Integer> second) {
    final Map<Integer, Integer> ids = new TreeMap<>();
    first.keySet().forEach(id -> ids.put(id, 0));
    second.keySet().forEach(id -> ids.put(id, 0));
    return List.copyOf(ids.keySet());
  }
}
