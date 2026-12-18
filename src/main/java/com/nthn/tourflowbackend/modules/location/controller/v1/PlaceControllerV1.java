package com.nthn.tourflowbackend.modules.location.controller.v1;

import com.nthn.tourflowbackend.modules.location.controller.PlaceController;
import com.nthn.tourflowbackend.modules.location.dto.PlaceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.PlaceResponse;
import com.nthn.tourflowbackend.modules.location.dto.PlaceUpdateRequest;
import com.nthn.tourflowbackend.modules.location.service.PlaceService;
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
 * Version 1 REST endpoints for places, secured by location permissions and
 * delegated to {@link PlaceService}.
 */
@RestController
@RequestMapping("/api/v1/places")
@RequiredArgsConstructor
@Slf4j
public class PlaceControllerV1 implements PlaceController {

  private final PlaceService placeService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('location:create')")
  public ResponseEntity<PlaceResponse> createPlace(
      @Valid @RequestBody final PlaceCreateRequest request) {
    log.debug("Creating place resource");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(placeService.createPlace(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('location:delete')")
  public ResponseEntity<Void> deletePlace(@PathVariable final Integer id) {
    log.debug("Soft-deleting place id={}", id);
    placeService.deletePlace(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('location:read')")
  public PlaceResponse getPlace(@PathVariable final Integer id) {
    log.debug("Loading place id={}", id);
    return placeService.getPlace(id);
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('location:read')")
  public Page<PlaceResponse> getPlaces(
      @RequestParam(required = false) final Integer districtId,
      @RequestParam(required = false) final String name,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing places");
    return placeService.getPlaces(districtId, name, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('location:update')")
  public ResponseEntity<PlaceResponse> updatePlace(
      @PathVariable final Integer id,
      @Valid @RequestBody final PlaceUpdateRequest request) {
    log.debug("Updating place id={}", id);
    return ResponseEntity.ok(placeService.updatePlace(id, request));
  }
}
