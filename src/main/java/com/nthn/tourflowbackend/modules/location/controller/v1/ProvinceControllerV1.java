package com.nthn.tourflowbackend.modules.location.controller.v1;

import com.nthn.tourflowbackend.modules.location.controller.ProvinceController;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceResponse;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceUpdateRequest;
import com.nthn.tourflowbackend.modules.location.service.ProvinceService;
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
 * Version 1 REST endpoints for provinces, secured by location permissions and
 * delegated to {@link ProvinceService}.
 */
@RestController
@RequestMapping("/api/v1/provinces")
@RequiredArgsConstructor
@Slf4j
public class ProvinceControllerV1 implements ProvinceController {

  private final ProvinceService provinceService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('location:create')")
  public ResponseEntity<ProvinceResponse> createProvince(
      @Valid @RequestBody final ProvinceCreateRequest request) {
    log.debug("Creating location resource type={}", "province");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(provinceService.createProvince(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('location:delete')")
  public ResponseEntity<Void> deleteProvince(@PathVariable final Integer id) {
    log.debug("Soft-deleting province id={}", id);
    provinceService.deleteProvince(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('location:read')")
  public ProvinceResponse getProvince(@PathVariable final Integer id) {
    log.debug("Loading province id={}", id);
    return provinceService.getProvince(id);
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('location:read')")
  public Page<ProvinceResponse> getProvinces(
      @RequestParam(required = false) final String name,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing location resources type={}", "province");
    return provinceService.getProvinces(name, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('location:update')")
  public ResponseEntity<ProvinceResponse> updateProvince(
      @PathVariable final Integer id,
      @Valid @RequestBody final ProvinceUpdateRequest request) {
    log.debug("Updating province id={}", id);
    return ResponseEntity.ok(provinceService.updateProvince(id, request));
  }
}
