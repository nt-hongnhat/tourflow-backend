package com.nthn.tourflowbackend.modules.profile.controller.v1;

import com.nthn.tourflowbackend.modules.profile.controller.AgencyController;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyResponse;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.service.AgencyService;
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
 * Version 1 REST endpoints for agencies, guarded by their seeded authorities.
 */
@RestController
@RequestMapping("/api/v1/agencies")
@RequiredArgsConstructor
@Slf4j
public class AgencyControllerV1 implements AgencyController {

  private final AgencyService agencyService;

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('agency:read')")
  public Page<AgencyResponse> getAgencies(
      @RequestParam(required = false) final String name,
      @RequestParam(required = false) final String phone,
      @RequestParam(required = false) final Boolean active,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing profile resources type={}", "agency");
    return agencyService.getAgencies(name, phone, active, pageable);
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('agency:read')")
  public AgencyResponse getAgency(@PathVariable final Integer id) {
    log.debug("Loading agency id={}", id);
    return agencyService.getAgency(id);
  }

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('agency:manage')")
  public ResponseEntity<AgencyResponse> createAgency(
      @Valid @RequestBody final AgencyCreateRequest request) {
    log.debug("Creating profile resource type={}", "agency");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(agencyService.createAgency(request));
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('agency:manage')")
  public ResponseEntity<AgencyResponse> updateAgency(
      @PathVariable final Integer id,
      @Valid @RequestBody final AgencyUpdateRequest request) {
    log.debug("Updating agency id={}", id);
    return ResponseEntity.ok(agencyService.updateAgency(id, request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('agency:manage')")
  public ResponseEntity<Void> deleteAgency(@PathVariable final Integer id) {
    log.debug("Soft-deleting agency id={}", id);
    agencyService.deleteAgency(id);
    return ResponseEntity.noContent().build();
  }
}
