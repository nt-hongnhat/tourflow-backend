package com.nthn.tourflowbackend.modules.profile.controller;

import com.nthn.tourflowbackend.modules.profile.dto.EmployeeCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeResponse;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for employee management. */
public interface EmployeeController {

  /**
   * Creates an employee linked to an active account.
   *
   * @param request validated employee fields
   * @return the created employee response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the account is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     unique profile field or account mapping is already assigned
   */
  ResponseEntity<EmployeeResponse> createEmployee(
      @Valid EmployeeCreateRequest request);

  /**
   * Soft deletes an employee.
   *
   * @param id employee identifier
   * @return an HTTP 204 response with no body
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the employee is missing
   */
  ResponseEntity<Void> deleteEmployee(Integer id);

  /**
   * Loads an active employee.
   *
   * @param id employee identifier
   * @return the employee response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the employee is missing
   */
  EmployeeResponse getEmployee(Integer id);

  /**
   * Lists employees matching the supplied filters.
   *
   * @param name optional full-name fragment
   * @param phone optional exact phone filter
   * @param accountId optional account identifier
   * @param active optional active-state filter
   * @param pageable requested page and sort order
   * @return the paginated employee response
   */
  Page<EmployeeResponse> getEmployees(
      String name,
      String phone,
      Integer accountId,
      Boolean active,
      Pageable pageable);

  /**
   * Updates an employee.
   *
   * @param id employee identifier
   * @param request validated replacement fields
   * @return the updated employee response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the employee or account is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     unique profile field or account mapping is already assigned
   */
  ResponseEntity<EmployeeResponse> updateEmployee(
      Integer id, @Valid EmployeeUpdateRequest request);
}
