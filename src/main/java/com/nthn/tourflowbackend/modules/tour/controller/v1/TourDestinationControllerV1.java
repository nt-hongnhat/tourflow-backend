package com.nthn.tourflowbackend.modules.tour.controller.v1;

import com.nthn.tourflowbackend.modules.tour.controller.TourDestinationController;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import com.nthn.tourflowbackend.modules.tour.service.TourDestinationService;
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

/**
 * Version 1 REST endpoints for tour destinations, secured by tour permissions.
 */
@RestController
@RequestMapping("/api/v1/tour-destinations")
@RequiredArgsConstructor
@Slf4j
public class TourDestinationControllerV1 implements TourDestinationController {

  private final TourDestinationService tourDestinationService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('tour:create')")
  public ResponseEntity<TourDestinationResponse> createTourDestination(
      @Valid @RequestBody final TourDestinationCreateRequest request) {
    log.debug(
        "Creating tour destination tourId={} placeId={}",
        request.tourId(),
        request.placeId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(tourDestinationService.createTourDestination(request));
  }

  @Override
  @DeleteMapping("/{tourId}/{placeId}")
  @PreAuthorize("hasAuthority('tour:delete')")
  public ResponseEntity<Void> deleteTourDestination(
      @PathVariable final Integer tourId, @PathVariable final Integer placeId) {
    log.debug(
        "Soft-deleting tour destination tourId={} placeId={}", tourId, placeId);
    tourDestinationService.deleteTourDestination(
        new TourDestinationId(tourId, placeId));
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{tourId}/{placeId}")
  public TourDestinationResponse getTourDestination(
      @PathVariable final Integer tourId, @PathVariable final Integer placeId) {
    log.debug("Loading tour destination tourId={} placeId={}", tourId, placeId);
    return tourDestinationService.getTourDestination(
        new TourDestinationId(tourId, placeId));
  }

  @Override
  @GetMapping
  public Page<TourDestinationResponse> getTourDestinations(
      @RequestParam(required = false) final Integer tourId,
      @RequestParam(required = false) final Integer placeId,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing tour destinations");
    return tourDestinationService.getTourDestinations(
        tourId, placeId, pageable);
  }

  @Override
  @PutMapping("/{tourId}/{placeId}")
  @PreAuthorize("hasAuthority('tour:update')")
  public ResponseEntity<TourDestinationResponse> updateTourDestination(
      @PathVariable final Integer tourId,
      @PathVariable final Integer placeId,
      @Valid @RequestBody final TourDestinationUpdateRequest request) {
    log.debug(
        "Updating tour destination tourId={} placeId={}", tourId, placeId);
    return ResponseEntity.ok(
        tourDestinationService.updateTourDestination(
            new TourDestinationId(tourId, placeId), request));
  }
}
