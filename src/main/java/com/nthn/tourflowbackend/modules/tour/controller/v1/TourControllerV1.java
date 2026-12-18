package com.nthn.tourflowbackend.modules.tour.controller.v1;

import com.nthn.tourflowbackend.modules.tour.controller.TourController;
import com.nthn.tourflowbackend.modules.tour.dto.TourCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.service.TourService;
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

/** Version 1 REST endpoints for tours, secured by tour permissions. */
@RestController
@RequestMapping("/api/v1/tours")
@RequiredArgsConstructor
@Slf4j
public class TourControllerV1 implements TourController {

  private final TourService tourService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('tour:create')")
  public ResponseEntity<TourResponse> createTour(
      @Valid @RequestBody final TourCreateRequest request) {
    log.debug("Creating tour");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(tourService.createTour(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:delete')")
  public ResponseEntity<Void> deleteTour(@PathVariable final Integer id) {
    log.debug("Soft-deleting tour id={}", id);
    tourService.deleteTour(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  public TourResponse getTour(@PathVariable final Integer id) {
    log.debug("Loading tour id={}", id);
    return tourService.getTour(id);
  }

  @Override
  @GetMapping
  public Page<TourResponse> getTours(
      @RequestParam(required = false) final Integer tourGroupId,
      @RequestParam(required = false) final Integer departurePlaceId,
      @RequestParam(required = false) final Integer destinationPlaceId,
      @RequestParam(required = false) final String name,
      @RequestParam(required = false) final Boolean active,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing tours");
    return tourService.getTours(
        tourGroupId,
        departurePlaceId,
        destinationPlaceId,
        name,
        active,
        pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:update')")
  public ResponseEntity<TourResponse> updateTour(
      @PathVariable final Integer id,
      @Valid @RequestBody final TourUpdateRequest request) {
    log.debug("Updating tour id={}", id);
    return ResponseEntity.ok(tourService.updateTour(id, request));
  }
}
