package com.nthn.tourflowbackend.modules.tour.controller.v1;

import com.nthn.tourflowbackend.modules.tour.controller.TourScheduleController;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.service.TourScheduleService;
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

/** Version 1 REST endpoints for schedules, secured by tour permissions. */
@RestController
@RequestMapping("/api/v1/tour-schedules")
@RequiredArgsConstructor
@Slf4j
public class TourScheduleControllerV1 implements TourScheduleController {

  private final TourScheduleService tourScheduleService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('tour:create')")
  public ResponseEntity<TourScheduleResponse> createTourSchedule(
      @Valid @RequestBody final TourScheduleCreateRequest request) {
    log.debug("Creating tour schedule tourId={}", request.tourId());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(tourScheduleService.createTourSchedule(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:delete')")
  public ResponseEntity<Void> deleteTourSchedule(
      @PathVariable final Integer id) {
    log.debug("Soft-deleting tour schedule id={}", id);
    tourScheduleService.deleteTourSchedule(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  public TourScheduleResponse getTourSchedule(@PathVariable final Integer id) {
    log.debug("Loading tour schedule id={}", id);
    return tourScheduleService.getTourSchedule(id);
  }

  @Override
  @GetMapping
  public Page<TourScheduleResponse> getTourSchedules(
      @RequestParam(required = false) final Integer tourId,
      @RequestParam(required = false) final Integer dayNumber,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing tour schedules");
    return tourScheduleService.getTourSchedules(tourId, dayNumber, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:update')")
  public ResponseEntity<TourScheduleResponse> updateTourSchedule(
      @PathVariable final Integer id,
      @Valid @RequestBody final TourScheduleUpdateRequest request) {
    log.debug("Updating tour schedule id={}", id);
    return ResponseEntity.ok(
        tourScheduleService.updateTourSchedule(id, request));
  }
}
