package com.nthn.tourflowbackend.modules.location.controller.v1;

import com.nthn.tourflowbackend.modules.location.controller.DistrictController;
import com.nthn.tourflowbackend.modules.location.dto.DistrictCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.DistrictResponse;
import com.nthn.tourflowbackend.modules.location.dto.DistrictUpdateRequest;
import com.nthn.tourflowbackend.modules.location.service.DistrictService;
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
 * Version 1 REST endpoints for districts, secured by location permissions and
 * delegated to {@link DistrictService}.
 */
@RestController
@RequestMapping("/api/v1/districts")
@RequiredArgsConstructor
@Slf4j
public class DistrictControllerV1 implements DistrictController {

  private final DistrictService districtService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('location:create')")
  public ResponseEntity<DistrictResponse> createDistrict(
      @Valid @RequestBody final DistrictCreateRequest request) {
    log.debug("Creating district resource");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(districtService.createDistrict(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('location:delete')")
  public ResponseEntity<Void> deleteDistrict(@PathVariable final Integer id) {
    log.debug("Soft-deleting district id={}", id);
    districtService.deleteDistrict(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('location:read')")
  public DistrictResponse getDistrict(@PathVariable final Integer id) {
    log.debug("Loading district id={}", id);
    return districtService.getDistrict(id);
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('location:read')")
  public Page<DistrictResponse> getDistricts(
      @RequestParam(required = false) final Integer provinceId,
      @RequestParam(required = false) final String name,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing districts");
    return districtService.getDistricts(provinceId, name, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('location:update')")
  public ResponseEntity<DistrictResponse> updateDistrict(
      @PathVariable final Integer id,
      @Valid @RequestBody final DistrictUpdateRequest request) {
    log.debug("Updating district id={}", id);
    return ResponseEntity.ok(districtService.updateDistrict(id, request));
  }
}
