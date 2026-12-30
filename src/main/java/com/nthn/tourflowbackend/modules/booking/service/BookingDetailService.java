package com.nthn.tourflowbackend.modules.booking.service;

import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailUpdateRequest;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Defines booking-line operations and the inventory reservation side effects.
 */
public interface BookingDetailService {

  /**
   * Adds a ticket line to an owned pending booking and reserves departure
   * capacity.
   *
   * @param bookingId parent booking identifier
   * @param request validated ticket identifier and quantity
   * @param actorAccountId authenticated account identifier
   * @return the persisted detail with price and surcharge snapshots
   */
  BookingDetailResponse createDetail(
      Integer bookingId,
      BookingDetailCreateRequest request,
      Integer actorAccountId);

  /**
   * Creates all ticket lines for a newly persisted booking in the caller's
   * transaction.
   *
   * @param booking persisted booking parent
   * @param requests validated requested ticket lines
   * @return saved detail models
   */
  List<BookingDetail> createDetails(
      Booking booking, List<BookingDetailCreateRequest> requests);

  /**
   * Soft-deletes an owned detail and releases its reserved capacity.
   *
   * @param id detail identifier
   * @param actorAccountId authenticated account identifier
   * @param deleteAll whether the caller may delete any booking detail
   */
  void deleteDetail(Integer id, Integer actorAccountId, boolean deleteAll);

  /**
   * Loads one detail after enforcing booking ownership unless the caller can
   * access all bookings.
   *
   * @param id detail identifier
   * @param actorAccountId authenticated account identifier
   * @param readAll whether the caller has the all-bookings permission
   * @return the requested detail
   */
  BookingDetailResponse getDetail(
      Integer id, Integer actorAccountId, boolean readAll);

  /**
   * Lists active details after verifying access to the parent booking.
   *
   * @param bookingId parent booking identifier
   * @param actorAccountId authenticated account identifier
   * @param readAll whether the caller has the all-bookings permission
   * @param pageable requested page and sort order
   * @return a page of booking details
   */
  Page<BookingDetailResponse> getDetails(
      Integer bookingId,
      Integer actorAccountId,
      boolean readAll,
      Pageable pageable);

  /**
   * Releases reserved departure capacity for all active lines in a booking.
   *
   * @param bookingId booking identifier
   */
  void releaseReservedSlots(Integer bookingId);

  /**
   * Soft-deletes the active detail rows belonging to a booking and releases
   * their reserved departure capacity when appropriate.
   *
   * @param booking booking whose detail rows are deleted
   */
  void softDeleteBookingDetails(Booking booking);

  /**
   * Updates the ticket or quantity on a detail and adjusts its inventory
   * reservation atomically.
   *
   * @param id detail identifier
   * @param request validated replacement ticket and quantity
   * @return the updated detail snapshot
   */
  BookingDetailResponse updateDetail(
      Integer id, BookingDetailUpdateRequest request);
}
