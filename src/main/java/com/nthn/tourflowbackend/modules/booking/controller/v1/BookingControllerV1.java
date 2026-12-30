package com.nthn.tourflowbackend.modules.booking.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.booking.controller.BookingController;
import com.nthn.tourflowbackend.modules.booking.dto.BookingCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingUpdateRequest;
import com.nthn.tourflowbackend.modules.booking.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Version 1 REST endpoints for customer bookings. */
@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
@Slf4j
public class BookingControllerV1 implements BookingController {

  private static final String READ_ALL_AUTHORITY = "booking:read_all";

  private final BookingService bookingService;

  /** {@inheritDoc} */
  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('booking:create')")
  public ResponseEntity<BookingResponse> createBooking(
      @Valid @RequestBody final BookingCreateRequest request,
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug("Creating Booking customerId={}", request.customerId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(bookingService.createBooking(request, principal.accountId()));
  }

  /** {@inheritDoc} */
  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('booking:delete')")
  public ResponseEntity<Void> deleteBooking(@PathVariable final Integer id) {
    log.debug("Soft-deleting Booking id={}", id);
    bookingService.deleteBooking(id);
    return ResponseEntity.noContent().build();
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('booking:read_own') or hasAuthority('booking:read_all')")
  public BookingResponse getBooking(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication) {
    log.debug("Loading Booking id={}", id);
    return bookingService.getBooking(
        id,
        principal.accountId(),
        hasAuthority(authentication, READ_ALL_AUTHORITY));
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('booking:read_all')")
  public Page<BookingResponse> getBookings(
      @RequestParam(required = false) final Integer customerId,
      @RequestParam(required = false) final String paymentStatus,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug(
        "Searching bookings customerId={} page={} size={}",
        customerId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return bookingService.getBookings(customerId, paymentStatus, pageable);
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping("/me")
  @PreAuthorize("hasAuthority('booking:read_own')")
  public Page<BookingResponse> getOwnBookings(
      @AuthenticationPrincipal final AccountPrincipal principal,
      @RequestParam(required = false) final String paymentStatus,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug(
        "Searching own bookings page={} size={}",
        pageable.getPageNumber(),
        pageable.getPageSize());
    return bookingService.getOwnBookings(
        principal.accountId(), paymentStatus, pageable);
  }

  /** {@inheritDoc} */
  @Override
  @PatchMapping("/{id}/cancel")
  @PreAuthorize("hasAuthority('booking:cancel_own')")
  public ResponseEntity<Void> cancelBooking(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug("Cancelling own Booking id={}", id);
    bookingService.cancelBooking(id, principal.accountId());
    return ResponseEntity.noContent().build();
  }

  /** {@inheritDoc} */
  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('booking:update_status')")
  public ResponseEntity<BookingResponse> updateBooking(
      @PathVariable final Integer id,
      @Valid @RequestBody final BookingUpdateRequest request) {
    log.debug("Updating Booking status id={}", id);
    return ResponseEntity.ok(bookingService.updateBooking(id, request));
  }

  private static boolean hasAuthority(
      final Authentication authentication, final String authority) {
    return authentication.getAuthorities().stream()
        .anyMatch(granted -> authority.equals(granted.getAuthority()));
  }
}
