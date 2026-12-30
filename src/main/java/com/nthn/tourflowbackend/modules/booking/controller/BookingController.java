package com.nthn.tourflowbackend.modules.booking.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.booking.dto.BookingCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

/** Defines the HTTP contract for booking lifecycle operations. */
public interface BookingController {

  /**
   * Cancels an owned pending booking.
   *
   * @param id booking identifier
   * @param principal authenticated account
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> cancelBooking(Integer id, AccountPrincipal principal);

  /**
   * Creates an account-owned booking and its requested ticket details.
   *
   * @param request validated booking data
   * @param principal authenticated customer account
   * @return the created booking with HTTP 201
   */
  ResponseEntity<BookingResponse> createBooking(
      @Valid BookingCreateRequest request, AccountPrincipal principal);

  /**
   * Soft-deletes a booking and its active detail rows.
   *
   * @param id booking identifier
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteBooking(Integer id);

  /**
   * Loads a booking after applying owner or all-bookings access.
   *
   * @param id booking identifier
   * @param principal authenticated account
   * @param authentication current authorities
   * @return the requested booking
   */
  BookingResponse getBooking(
      Integer id, AccountPrincipal principal, Authentication authentication);

  /**
   * Lists bookings using optional customer and payment-status filters.
   *
   * @param customerId optional customer profile identifier
   * @param paymentStatus optional exact payment-status filter
   * @param pageable requested page and sort order
   * @return the requested page of bookings
   */
  Page<BookingResponse> getBookings(
      Integer customerId, String paymentStatus, Pageable pageable);

  /**
   * Lists only bookings owned by the authenticated account.
   *
   * @param principal authenticated account
   * @param paymentStatus optional exact payment-status filter
   * @param pageable requested page and sort order
   * @return the requested page of owned bookings
   */
  Page<BookingResponse> getOwnBookings(
      AccountPrincipal principal, String paymentStatus, Pageable pageable);

  /**
   * Updates booking fields and payment status for a booking manager.
   *
   * @param id booking identifier
   * @param request validated replacement fields
   * @return the updated booking with HTTP 200
   */
  ResponseEntity<BookingResponse> updateBooking(
      Integer id, @Valid BookingUpdateRequest request);
}
