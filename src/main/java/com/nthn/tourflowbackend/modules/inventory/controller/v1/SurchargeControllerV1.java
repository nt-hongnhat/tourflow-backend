package com.nthn.tourflowbackend.modules.inventory.controller.v1;

import com.nthn.tourflowbackend.modules.inventory.controller.SurchargeController;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.service.SurchargeService;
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

/** Version 1 REST endpoints for surcharge catalog management. */
@RestController
@RequestMapping("/api/v1/surcharges")
@RequiredArgsConstructor
@Slf4j
public class SurchargeControllerV1 implements SurchargeController {

  private final SurchargeService surchargeService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('surcharge:manage')")
  public ResponseEntity<SurchargeResponse> createSurcharge(
      @Valid @RequestBody final SurchargeCreateRequest request) {
    log.debug("Creating surcharge");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(surchargeService.createSurcharge(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('surcharge:manage')")
  public ResponseEntity<Void> deleteSurcharge(@PathVariable final Integer id) {
    log.debug("Soft-deleting surcharge id={}", id);
    surchargeService.deleteSurcharge(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('surcharge:read')")
  public Page<SurchargeResponse> getSurcharges(
      @RequestParam(required = false) final String name,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing surcharges");
    return surchargeService.getSurcharges(name, pageable);
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('surcharge:read')")
  public SurchargeResponse getSurcharge(@PathVariable final Integer id) {
    log.debug("Loading surcharge id={}", id);
    return surchargeService.getSurcharge(id);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('surcharge:manage')")
  public ResponseEntity<SurchargeResponse> updateSurcharge(
      @PathVariable final Integer id,
      @Valid @RequestBody final SurchargeUpdateRequest request) {
    log.debug("Updating surcharge id={}", id);
    return ResponseEntity.ok(surchargeService.updateSurcharge(id, request));
  }
}
