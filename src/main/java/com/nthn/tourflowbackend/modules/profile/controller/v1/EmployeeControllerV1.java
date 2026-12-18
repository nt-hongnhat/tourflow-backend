package com.nthn.tourflowbackend.modules.profile.controller.v1;

import com.nthn.tourflowbackend.modules.profile.controller.EmployeeController;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeResponse;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.service.EmployeeService;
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
 * Version 1 REST endpoints for employees, secured by their seeded authorities
 * and delegated to {@link EmployeeService}.
 */
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Slf4j
public class EmployeeControllerV1 implements EmployeeController {

  private final EmployeeService employeeService;

  @Override
  @PostMapping
  @PreAuthorize("hasAuthority('employee:manage')")
  public ResponseEntity<EmployeeResponse> createEmployee(
      @Valid @RequestBody final EmployeeCreateRequest request) {
    log.debug("Creating employee");
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(employeeService.createEmployee(request));
  }

  @Override
  @DeleteMapping("/{id}")
  @PreAuthorize("hasAuthority('employee:manage')")
  public ResponseEntity<Void> deleteEmployee(@PathVariable final Integer id) {
    log.debug("Soft-deleting employee id={}", id);
    employeeService.deleteEmployee(id);
    return ResponseEntity.noContent().build();
  }

  @Override
  @GetMapping("/{id}")
  @PreAuthorize("hasAuthority('employee:read_all')")
  public EmployeeResponse getEmployee(@PathVariable final Integer id) {
    log.debug("Loading employee id={}", id);
    return employeeService.getEmployee(id);
  }

  @Override
  @GetMapping
  @PreAuthorize("hasAuthority('employee:read_all')")
  public Page<EmployeeResponse> getEmployees(
      @RequestParam(required = false) final String name,
      @RequestParam(required = false) final String phone,
      @RequestParam(required = false) final Integer accountId,
      @RequestParam(required = false) final Boolean active,
      @PageableDefault(size = 20, sort = "id") final Pageable pageable) {
    log.debug("Listing employees");
    return employeeService.getEmployees(
        name, phone, accountId, active, pageable);
  }

  @Override
  @PutMapping("/{id}")
  @PreAuthorize("hasAuthority('employee:manage')")
  public ResponseEntity<EmployeeResponse> updateEmployee(
      @PathVariable final Integer id,
      @Valid @RequestBody final EmployeeUpdateRequest request) {
    log.debug("Updating employee id={}", id);
    return ResponseEntity.ok(employeeService.updateEmployee(id, request));
  }
}
