package com.nthn.tourflowbackend.modules.tour.controller.v1;

import com.nthn.tourflowbackend.modules.tour.controller.TourGroupController;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.service.TourGroupService;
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

/** Version 1 REST endpoints for tour groups, secured by tour permissions. */
@RestController
@RequestMapping("/api/v1/tour-groups")
@RequiredArgsConstructor
@Slf4j
public class TourGroupControllerV1 implements TourGroupController {

  private final TourGroupService tourGroupService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('tour:create')")
  public ResponseEntity<TourGroupResponse> createTourGroup(
      @Valid @RequestBody final TourGroupCreateRequest request) {
    log.debug("Creating tour group");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(tourGroupService.createTourGroup(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:delete')")
  public ResponseEntity<Void> deleteTourGroup(@PathVariable final Integer id) {
    log.debug("Soft-deleting tour group id={}", id);
    tourGroupService.deleteTourGroup(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  public TourGroupResponse getTourGroup(@PathVariable final Integer id) {
    log.debug("Loading tour group id={}", id);
    return tourGroupService.getTourGroup(id);
  }

  @Override
  @GetMapping
  public Page<TourGroupResponse> getTourGroups(
      @RequestParam(required = false) final Integer categoryId,
      @RequestParam(required = false) final String name,
      @RequestParam(required = false) final String slug,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing tour groups");
    return tourGroupService.getTourGroups(categoryId, name, slug, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('tour:update')")
  public ResponseEntity<TourGroupResponse> updateTourGroup(
      @PathVariable final Integer id,
      @Valid @RequestBody final TourGroupUpdateRequest request) {
    log.debug("Updating tour group id={}", id);
    return ResponseEntity.ok(tourGroupService.updateTourGroup(id, request));
  }
}
