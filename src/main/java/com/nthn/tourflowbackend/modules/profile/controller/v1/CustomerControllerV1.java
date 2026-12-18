package com.nthn.tourflowbackend.modules.profile.controller.v1;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.profile.controller.CustomerController;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerResponse;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
 * Version 1 REST endpoints for customers, secured by their seeded authorities
 * and delegated to {@link CustomerService}.
 */
@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerControllerV1 implements CustomerController {

  private final CustomerService customerService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('customer:manage')")
  public ResponseEntity<CustomerResponse> createCustomer(
      @Valid @RequestBody final CustomerCreateRequest request) {
    log.debug("Creating customer");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(customerService.createCustomer(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('customer:manage')")
  public ResponseEntity<Void> deleteCustomer(@PathVariable final Integer id) {
    log.debug("Soft-deleting customer id={}", id);
    customerService.deleteCustomer(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('customer:read_all')")
  public CustomerResponse getCustomer(@PathVariable final Integer id) {
    log.debug("Loading customer id={}", id);
    return customerService.getCustomer(id);
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('customer:read_all')")
  public Page<CustomerResponse> getCustomers(
      @RequestParam(required = false) final String name,
      @RequestParam(required = false) final String phone,
      @RequestParam(required = false) final Integer accountId,
      @RequestParam(required = false) final Boolean active,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing customers");
    return customerService.getCustomers(
        name, phone, accountId, active, pageable);
  }

  @Override
  @GetMapping("/me")
  @PreAuthorize("hasAuthority('customer:read_own')")
  public CustomerResponse getOwnCustomer(
      @AuthenticationPrincipal final AccountPrincipal principal) {
    log.debug("Loading customer for account id={}", principal.accountId());
    return customerService.getOwnCustomer(principal.accountId());
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('customer:manage')")
  public ResponseEntity<CustomerResponse> updateCustomer(
      @PathVariable final Integer id,
      @Valid @RequestBody final CustomerUpdateRequest request) {
    log.debug("Updating customer id={}", id);
    return ResponseEntity.ok(customerService.updateCustomer(id, request));
  }

  @Override
  @PutMapping("/me")
  @PreAuthorize("hasAuthority('customer:update_own')")
  public ResponseEntity<CustomerResponse> updateOwnCustomer(
      @AuthenticationPrincipal final AccountPrincipal principal,
      @Valid @RequestBody final CustomerUpdateRequest request) {
    log.debug("Updating customer for account id={}", principal.accountId());
    return ResponseEntity.ok(
        customerService.updateOwnCustomer(principal.accountId(), request));
  }
}
