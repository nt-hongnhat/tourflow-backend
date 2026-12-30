package com.nthn.tourflowbackend.modules.inventory.controller.v1;

import com.nthn.tourflowbackend.modules.inventory.controller.TourTicketController;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.service.TourTicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Version 1 REST endpoints for tour ticket inventory. */
@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
@Slf4j
public class TourTicketControllerV1 implements TourTicketController {

  private final TourTicketService ticketService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('ticket:manage')")
  public ResponseEntity<TourTicketResponse> createTicket(
      @Valid @RequestBody final TourTicketCreateRequest request) {
    log.debug(
        "Creating ticket departureId={} agencyId={}",
        request.departureId(),
        request.agencyId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(ticketService.createTicket(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('ticket:manage')")
  public ResponseEntity<Void> deleteTicket(@PathVariable final Integer id) {
    log.debug("Soft-deleting ticket id={}", id);
    ticketService.deleteTicket(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('ticket:read')")
  public TourTicketResponse getTicket(@PathVariable final Integer id) {
    log.debug("Loading ticket id={}", id);
    return ticketService.getTicket(id);
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('ticket:read')")
  public Page<TourTicketResponse> getTickets(
      @RequestParam(required = false) final Integer departureId,
      @RequestParam(required = false) final Integer agencyId,
      @RequestParam(required = false) final String name,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug(
        "Listing tickets departureId={} agencyId={}", departureId, agencyId);
    return ticketService.getTickets(departureId, agencyId, name, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('ticket:manage')")
  public ResponseEntity<TourTicketResponse> updateTicket(
      @PathVariable final Integer id,
      @Valid @RequestBody final TourTicketUpdateRequest request) {
    log.debug("Updating ticket id={}", id);
    return ResponseEntity.ok(ticketService.updateTicket(id, request));
  }
}
