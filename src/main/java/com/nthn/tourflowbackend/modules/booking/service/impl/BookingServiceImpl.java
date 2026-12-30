package com.nthn.tourflowbackend.modules.booking.service.impl;

import com.nthn.tourflowbackend.common.constant.message.BookingMessageCode;
import com.nthn.tourflowbackend.common.constant.message.ProfileMessageCode;
import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.booking.dto.BookingCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingUpdateRequest;
import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import com.nthn.tourflowbackend.modules.booking.mapper.BookingMapper;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.repository.BookingDetailRepository;
import com.nthn.tourflowbackend.modules.booking.repository.BookingRepository;
import com.nthn.tourflowbackend.modules.booking.service.BookingDetailService;
import com.nthn.tourflowbackend.modules.booking.service.BookingService;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import com.nthn.tourflowbackend.modules.profile.repository.CustomerRepository;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implements booking lifecycle operations with ownership and inventory checks.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

  private static final String CANCELLED_STATUS = "CANCELLED";
  private static final String PENDING_STATUS = "PENDING";

  private final BookingDetailRepository bookingDetailRepository;
  private final BookingDetailService bookingDetailService;
  private final BookingMapper bookingMapper;
  private final BookingRepository bookingRepository;
  private final CustomerRepository customerRepository;

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void cancelBooking(final Integer id, final Integer actorAccountId) {
    final BookingEntity booking = (BookingEntity) requireBookingForUpdate(id);
    ensureOwnerOrReader(booking, actorAccountId, false);
    if (!PENDING_STATUS.equalsIgnoreCase(booking.getPaymentStatus())) {
      throw new InvalidStateException(
          BookingMessageCode.INVALID_STATUS_TRANSITION, HttpStatus.CONFLICT);
    }
    bookingDetailService.releaseReservedSlots(id);
    booking.setPaymentStatus(CANCELLED_STATUS);
    bookingRepository.save(booking);
    log.info("Cancelled Booking id={}", id);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public BookingResponse createBooking(
      final BookingCreateRequest request, final Integer actorAccountId) {
    final Customer customer =
        requireOwnedCustomer(request.customerId(), actorAccountId);
    if (!PENDING_STATUS.equalsIgnoreCase(request.paymentStatus())) {
      throw new InvalidStateException(
          BookingMessageCode.INVALID_STATUS_TRANSITION, HttpStatus.CONFLICT);
    }
    if (request.items().isEmpty()) {
      throw new InvalidStateException(
          BookingMessageCode.EMPTY_ITEMS, HttpStatus.BAD_REQUEST);
    }

    final BookingEntity entity = bookingMapper.toEntity(request);
    entity.setCustomer(customer);
    entity.setPaymentStatus(PENDING_STATUS);
    final Booking saved = bookingRepository.save(entity);
    bookingDetailService.createDetails(saved, request.items());
    log.info("Created Booking id={}", saved.getId());
    return toResponse(saved);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public void deleteBooking(final Integer id) {
    final BookingEntity booking = (BookingEntity) requireBookingForUpdate(id);
    bookingDetailService.softDeleteBookingDetails(booking);
    booking.setDeleted(true);
    bookingRepository.save(booking);
    log.info("Soft-deleted Booking id={}", id);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public BookingResponse getBooking(
      final Integer id, final Integer actorAccountId, final boolean readAll) {
    final Booking booking = requireBooking(id);
    ensureOwnerOrReader(booking, actorAccountId, readAll);
    return toResponse(booking);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Page<BookingResponse> getBookings(
      final Integer customerId,
      final String paymentStatus,
      final Pageable pageable) {
    return bookingRepository
        .search(customerId, null, normalizeFilter(paymentStatus), pageable)
        .map(this::toResponse);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Page<BookingResponse> getOwnBookings(
      final Integer actorAccountId,
      final String paymentStatus,
      final Pageable pageable) {
    return bookingRepository
        .search(null, actorAccountId, normalizeFilter(paymentStatus), pageable)
        .map(this::toResponse);
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public BookingResponse updateBooking(
      final Integer id, final BookingUpdateRequest request) {
    final BookingEntity booking = (BookingEntity) requireBookingForUpdate(id);
    if (isCancelled(booking.getPaymentStatus())
        && !isCancelled(request.paymentStatus())) {
      throw new InvalidStateException(
          BookingMessageCode.INVALID_STATUS_TRANSITION, HttpStatus.CONFLICT);
    }
    final Customer customer = requireActiveCustomer(request.customerId());
    if (!isCancelled(booking.getPaymentStatus())
        && isCancelled(request.paymentStatus())) {
      bookingDetailService.releaseReservedSlots(id);
    }
    bookingMapper.updateEntity(request, booking);
    booking.setCustomer(customer);
    final Booking saved = bookingRepository.save(booking);
    log.info("Updated Booking id={}", id);
    return toResponse(saved);
  }

  /** Resolves an active customer profile for a staff-managed update. */
  private @NonNull Customer requireActiveCustomer(final Integer customerId) {
    final Customer customer =
        customerRepository
            .findById(customerId)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    ProfileMessageCode.CUSTOMER_NOT_FOUND));
    ensureCustomerActive(customer);
    return customer;
  }

  /** Resolves an active booking or raises the localized not-found error. */
  private @NonNull Booking requireBooking(final Integer id) {
    return bookingRepository
        .findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                BookingMessageCode.BOOKING_NOT_FOUND));
  }

  /** Resolves a booking under a write lock for state-changing operations. */
  private @NonNull Booking requireBookingForUpdate(final Integer id) {
    return bookingRepository
        .findByIdForUpdate(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                BookingMessageCode.BOOKING_NOT_FOUND));
  }

  /** Resolves an active customer and verifies its account ownership. */
  private @NonNull Customer requireOwnedCustomer(
      final Integer customerId, final Integer actorAccountId) {
    final Customer customer =
        customerRepository
            .findByAccountId(actorAccountId)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    ProfileMessageCode.CUSTOMER_NOT_FOUND));
    if (!Objects.equals(customerId, customer.getId())) {
      throw new ForbiddenOperationException(
          BookingMessageCode.NOT_BOOKING_OWNER);
    }
    ensureCustomerActive(customer);
    return customer;
  }

  /** Maps a booking and its active detail rows to the API response. */
  private BookingResponse toResponse(final Booking booking) {
    return bookingMapper.toResponse(
        booking, bookingDetailRepository.findAllByBookingId(booking.getId()));
  }

  /** Rejects a customer profile that is disabled for booking. */
  private static void ensureCustomerActive(final Customer customer) {
    if (!Boolean.TRUE.equals(customer.getActive())) {
      throw new InvalidStateException(
          BookingMessageCode.CUSTOMER_INACTIVE,
          HttpStatus.UNPROCESSABLE_CONTENT);
    }
  }

  /**
   * Enforces booking ownership unless the caller has the all-bookings grant.
   */
  private static void ensureOwnerOrReader(
      final Booking booking,
      final Integer actorAccountId,
      final boolean readAll) {
    if (!readAll
        && (null == booking.getCustomer().getAccount()
            || !Objects.equals(
                booking.getCustomer().getAccount().getId(), actorAccountId))) {
      throw new ForbiddenOperationException(
          BookingMessageCode.NOT_BOOKING_OWNER);
    }
  }

  private static boolean isCancelled(final String status) {
    return CANCELLED_STATUS.equalsIgnoreCase(status);
  }

  /** Treats blank optional search values as absent. */
  private static @Nullable String normalizeFilter(final String value) {
    return null == value || value.isBlank() ? null : value.strip();
  }
}
