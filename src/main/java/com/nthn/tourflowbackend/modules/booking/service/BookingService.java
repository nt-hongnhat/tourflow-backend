package com.nthn.tourflowbackend.modules.booking.service;

import com.nthn.tourflowbackend.modules.booking.dto.BookingCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for customer bookings. */
public interface BookingService {

  /**
   * Cancels an owned pending booking and releases its reserved departure slots.
   *
   * @param id booking identifier
   * @param actorAccountId authenticated account identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the booking does not exist
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the caller does not own the booking
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the booking is not pending
   */
  void cancelBooking(Integer id, Integer actorAccountId);

  /**
   * Creates a pending booking for the authenticated customer's account.
   *
   * @param request validated booking data and requested ticket lines
   * @param actorAccountId authenticated account identifier
   * @return the created booking with its ticket snapshots
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the customer or a requested ticket does not exist
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the requested customer is not linked to the authenticated account
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     requested ticket or departure has insufficient remaining inventory
   */
  BookingResponse createBooking(
      BookingCreateRequest request, Integer actorAccountId);

  /**
   * Soft-deletes a booking and its detail rows, releasing its reserved
   * departure slots when the booking was not already cancelled.
   *
   * @param id booking identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the booking does not exist
   */
  void deleteBooking(Integer id);

  /**
   * Loads a booking after enforcing owner access unless the caller can read all
   * bookings.
   *
   * @param id booking identifier
   * @param actorAccountId authenticated account identifier
   * @param readAll whether the caller has the all-bookings permission
   * @return the booking and its active detail rows
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the booking does not exist
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the caller does not own the booking and cannot read all bookings
   */
  BookingResponse getBooking(
      Integer id, Integer actorAccountId, boolean readAll);

  /**
   * Searches active bookings using the supplied optional filters.
   *
   * @param customerId optional customer profile identifier
   * @param paymentStatus optional exact payment-status filter
   * @param pageable requested page and sort order
   * @return a page of matching bookings
   */
  Page<BookingResponse> getBookings(
      Integer customerId, String paymentStatus, Pageable pageable);

  /**
   * Lists bookings owned by the authenticated account.
   *
   * @param actorAccountId authenticated account identifier
   * @param paymentStatus optional exact payment-status filter
   * @param pageable requested page and sort order
   * @return a page of the account's bookings
   */
  Page<BookingResponse> getOwnBookings(
      Integer actorAccountId, String paymentStatus, Pageable pageable);

  /**
   * Updates booking fields and payment status for a caller with the status
   * management permission.
   *
   * @param id booking identifier
   * @param request validated replacement fields
   * @return the updated booking
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the booking or replacement customer does not exist
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     a cancelled booking is moved back to another state
   */
  BookingResponse updateBooking(Integer id, BookingUpdateRequest request);
}
