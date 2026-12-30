package com.nthn.tourflowbackend.modules.inventory.controller.v1;

import com.nthn.tourflowbackend.modules.inventory.controller.TourDepartureController;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.service.TourDepartureService;
import jakarta.validation.Valid;
import java.time.LocalDate;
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

/** Version 1 REST endpoints for scheduled tour departures. */
@RestController
@RequestMapping("/api/v1/departures")
@RequiredArgsConstructor
@Slf4j
public class TourDepartureControllerV1 implements TourDepartureController {

  private final TourDepartureService departureService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('departure:manage')")
  public ResponseEntity<TourDepartureResponse> createDeparture(
      @Valid @RequestBody final TourDepartureCreateRequest request) {
    log.debug("Creating departure for tourId={}", request.tourId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(departureService.createDeparture(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('departure:manage')")
  public ResponseEntity<Void> deleteDeparture(@PathVariable final Integer id) {
    log.debug("Soft-deleting departure id={}", id);
    departureService.deleteDeparture(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('departure:read')")
  public TourDepartureResponse getDeparture(@PathVariable final Integer id) {
    log.debug("Loading departure id={}", id);
    return departureService.getDeparture(id);
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('departure:read')")
  public Page<TourDepartureResponse> getDepartures(
      @RequestParam(required = false) final Integer tourId,
      @RequestParam(required = false) final LocalDate departureDateFrom,
      @RequestParam(required = false) final LocalDate departureDateTo,
      @RequestParam(required = false) final String status,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing departures tourId={} status={}", tourId, status);
    return departureService.getDepartures(
        tourId, departureDateFrom, departureDateTo, status, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('departure:manage')")
  public ResponseEntity<TourDepartureResponse> updateDeparture(
      @PathVariable final Integer id,
      @Valid @RequestBody final TourDepartureUpdateRequest request) {
    log.debug("Updating departure id={}", id);
    return ResponseEntity.ok(departureService.updateDeparture(id, request));
  }
}
