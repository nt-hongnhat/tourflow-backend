package com.nthn.tourflowbackend.modules.tour.controller.v1;

import com.nthn.tourflowbackend.modules.tour.controller.TourImageController;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourImageUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.service.TourImageService;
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

/** Version 1 REST endpoints for tour images, secured by tour permissions. */
@RestController
@RequestMapping("/api/v1/tour-images")
@RequiredArgsConstructor
@Slf4j
public class TourImageControllerV1 implements TourImageController {

  private final TourImageService tourImageService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('tour:create')")
  public ResponseEntity<TourImageResponse> createTourImage(
      @Valid @RequestBody final TourImageCreateRequest request) {
    log.debug("Creating tour image tourId={}", request.tourId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(tourImageService.createTourImage(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:delete')")
  public ResponseEntity<Void> deleteTourImage(@PathVariable final Integer id) {
    log.debug("Soft-deleting tour image id={}", id);
    tourImageService.deleteTourImage(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  public TourImageResponse getTourImage(@PathVariable final Integer id) {
    log.debug("Loading tour image id={}", id);
    return tourImageService.getTourImage(id);
  }

  @Override
  @GetMapping
  public Page<TourImageResponse> getTourImages(
      @RequestParam(required = false) final Integer tourId,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing tour images");
    return tourImageService.getTourImages(tourId, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:update')")
  public ResponseEntity<TourImageResponse> updateTourImage(
      @PathVariable final Integer id,
      @Valid @RequestBody final TourImageUpdateRequest request) {
    log.debug("Updating tour image id={}", id);
    return ResponseEntity.ok(tourImageService.updateTourImage(id, request));
  }
}
