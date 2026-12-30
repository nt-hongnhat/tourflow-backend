package com.nthn.tourflowbackend.modules.booking.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

/** Defines the HTTP contract for ticket lines within customer bookings. */
public interface BookingDetailController {

  /**
   * Adds a ticket detail to an owned pending booking.
   *
   * @param bookingId parent booking identifier
   * @param request validated ticket and quantity
   * @param principal authenticated account
   * @return the created detail with HTTP 201
   */
  ResponseEntity<BookingDetailResponse> createDetail(
      Integer bookingId,
      @Valid BookingDetailCreateRequest request,
      AccountPrincipal principal);

  /**
   * Soft-deletes a booking detail and releases its reserved departure slot.
   *
   * @param id detail identifier
   * @param principal authenticated account
   * @param authentication current authorities
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteDetail(
      Integer id, AccountPrincipal principal, Authentication authentication);

  /**
   * Loads a detail after applying owner or all-bookings access.
   *
   * @param id detail identifier
   * @param principal authenticated account
   * @param authentication current authorities
   * @return the requested detail
   */
  BookingDetailResponse getDetail(
      Integer id, AccountPrincipal principal, Authentication authentication);

  /**
   * Lists details after verifying access to their parent booking.
   *
   * @param bookingId parent booking identifier
   * @param principal authenticated account
   * @param authentication current authorities
   * @param pageable requested page and sort order
   * @return the requested page of details
   */
  Page<BookingDetailResponse> getDetails(
      Integer bookingId,
      AccountPrincipal principal,
      Authentication authentication,
      Pageable pageable);

  /**
   * Replaces a ticket line for a booking manager.
   *
   * @param id detail identifier
   * @param request validated replacement ticket and quantity
   * @return the updated detail with HTTP 200
   */
  ResponseEntity<BookingDetailResponse> updateDetail(
      Integer id, @Valid BookingDetailUpdateRequest request);
}
