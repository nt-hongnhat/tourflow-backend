package com.nthn.tourflowbackend.modules.inventory.controller.v1;

import com.nthn.tourflowbackend.modules.inventory.controller.TicketSurchargeController;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import com.nthn.tourflowbackend.modules.inventory.service.TicketSurchargeService;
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

/** Version 1 REST endpoints for ticket-to-surcharge assignments. */
@RestController
@RequestMapping("/api/v1/ticket-surcharges")
@RequiredArgsConstructor
@Slf4j
public class TicketSurchargeControllerV1 implements TicketSurchargeController {

  private final TicketSurchargeService ticketSurchargeService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('surcharge:manage')")
  public ResponseEntity<TicketSurchargeResponse> createAssignment(
      @Valid @RequestBody final TicketSurchargeCreateRequest request) {
    log.debug(
        "Creating ticket surcharge tourTicketId={} surchargeId={}",
        request.tourTicketId(),
        request.surchargeId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(ticketSurchargeService.createAssignment(request));
  }

  @Override
  @DeleteMapping("/{tourTicketId}/{surchargeId}")
  @PreAuthorize("hasAuthority('surcharge:manage')")
  public ResponseEntity<Void> deleteAssignment(
      @PathVariable final Integer tourTicketId,
      @PathVariable final Integer surchargeId) {
    log.debug(
        "Soft-deleting ticket surcharge tourTicketId={} surchargeId={}",
        tourTicketId,
        surchargeId);
    ticketSurchargeService.deleteAssignment(
        new TicketSurchargeId(tourTicketId, surchargeId));
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('surcharge:read')")
  public Page<TicketSurchargeResponse> getAssignments(
      @RequestParam(required = false) final Integer tourTicketId,
      @RequestParam(required = false) final Integer surchargeId,
      @PageableDefault(
              size = 20,
              sort = {"id.tourTicketId", "id.surchargeId"})
          final Pageable pageable) {
    log.debug(
        "Listing ticket surcharges tourTicketId={} surchargeId={}",
        tourTicketId,
        surchargeId);
    return ticketSurchargeService.getAssignments(
        tourTicketId, surchargeId, pageable);
  }

  @Override
  @GetMapping("/{tourTicketId}/{surchargeId}")
  @PreAuthorize("hasAuthority('surcharge:read')")
  public TicketSurchargeResponse getAssignment(
      @PathVariable final Integer tourTicketId,
      @PathVariable final Integer surchargeId) {
    log.debug(
        "Loading ticket surcharge tourTicketId={} surchargeId={}",
        tourTicketId,
        surchargeId);
    return ticketSurchargeService.getAssignment(
        new TicketSurchargeId(tourTicketId, surchargeId));
  }

  @Override
  @PutMapping("/{tourTicketId}/{surchargeId}")
  @PreAuthorize("hasAuthority('surcharge:manage')")
  public ResponseEntity<TicketSurchargeResponse> updateAssignment(
      @PathVariable final Integer tourTicketId,
      @PathVariable final Integer surchargeId,
      @Valid @RequestBody final TicketSurchargeUpdateRequest request) {
    log.debug(
        "Updating ticket surcharge tourTicketId={} surchargeId={}",
        tourTicketId,
        surchargeId);
    return ResponseEntity.ok(
        ticketSurchargeService.updateAssignment(
            new TicketSurchargeId(tourTicketId, surchargeId), request));
  }
}
