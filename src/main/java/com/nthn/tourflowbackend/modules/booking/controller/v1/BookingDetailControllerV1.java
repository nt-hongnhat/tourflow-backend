package com.nthn.tourflowbackend.modules.booking.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.booking.controller.BookingDetailController;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailUpdateRequest;
import com.nthn.tourflowbackend.modules.booking.service.BookingDetailService;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Version 1 REST endpoints for booking ticket details. */
@RestController
@RequestMapping("/api/v1/booking-details")
@RequiredArgsConstructor
@Slf4j
public class BookingDetailControllerV1 implements BookingDetailController {

  private static final String DELETE_ALL_AUTHORITY = "booking:delete";
  private static final String READ_ALL_AUTHORITY = "booking:read_all";

  private final BookingDetailService detailService;

  /** {@inheritDoc} */
  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('booking:create')")
  public ResponseEntity<BookingDetailResponse> createDetail(
      @RequestParam final Integer bookingId,
      @Valid @RequestBody final BookingDetailCreateRequest request,
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug(
        "Creating BookingDetail bookingId={} tourTicketId={}",
        bookingId,
        request.tourTicketId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(
            detailService.createDetail(
                bookingId, request, principal.accountId()));
  }

  /** {@inheritDoc} */
  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('booking:cancel_own') or hasAuthority('booking:delete')")
  public ResponseEntity<Void> deleteDetail(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication) {
    log.debug("Soft-deleting BookingDetail id={}", id);
    detailService.deleteDetail(
        id,
        principal.accountId(),
        hasAuthority(authentication, DELETE_ALL_AUTHORITY));
    return ResponseEntity.noContent().build();
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping("/{id}")
  @PreAuthorize(
      "hasAuthority('booking:read_own') or hasAuthority('booking:read_all')")
  public BookingDetailResponse getDetail(
      @PathVariable final Integer id,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication) {
    log.debug("Loading BookingDetail id={}", id);
    return detailService.getDetail(
        id,
        principal.accountId(),
        hasAuthority(authentication, READ_ALL_AUTHORITY));
  }

  /** {@inheritDoc} */
  @Override
  @GetMapping
  @PreAuthorize(
      "hasAuthority('booking:read_own') or hasAuthority('booking:read_all')")
  public Page<BookingDetailResponse> getDetails(
      @RequestParam final Integer bookingId,
      @AuthenticationPrincipal final AccountPrincipal principal,
      final Authentication authentication,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug(
        "Listing BookingDetail bookingId={} page={} size={}",
        bookingId,
        pageable.getPageNumber(),
        pageable.getPageSize());
    return detailService.getDetails(
        bookingId,
        principal.accountId(),
        hasAuthority(authentication, READ_ALL_AUTHORITY),
        pageable);
  }

  /** {@inheritDoc} */
  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('booking:update_status')")
  public ResponseEntity<BookingDetailResponse> updateDetail(
      @PathVariable final Integer id,
      @Valid @RequestBody final BookingDetailUpdateRequest request) {
    log.debug("Updating BookingDetail id={}", id);
    return ResponseEntity.ok(detailService.updateDetail(id, request));
  }

  private static boolean hasAuthority(
      final Authentication authentication, final String authority) {
    return authentication.getAuthorities().stream()
        .anyMatch(granted -> authority.equals(granted.getAuthority()));
  }
}
