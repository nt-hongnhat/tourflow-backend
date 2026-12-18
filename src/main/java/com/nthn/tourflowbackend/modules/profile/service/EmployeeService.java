package com.nthn.tourflowbackend.modules.profile.service;

import com.nthn.tourflowbackend.modules.profile.dto.EmployeeCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeResponse;
import com.nthn.tourflowbackend.modules.profile.dto.EmployeeUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines operations for employees linked to active accounts. */
public interface EmployeeService {

  /**
   * Creates an employee linked to an active account.
   *
   * @param request validated employee data with account identifier
   * @return the created employee response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the account does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     account, phone, or ID card is already assigned
   */
  EmployeeResponse createEmployee(EmployeeCreateRequest request);

  /**
   * Soft deletes an active employee and updates its deletion audit fields.
   *
   * @param id employee identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the employee does not exist
   */
  void deleteEmployee(Integer id);

  /**
   * Loads an active employee.
   *
   * @param id employee identifier
   * @return the employee response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the employee does not exist
   */
  EmployeeResponse getEmployee(Integer id);

  /**
   * Searches active employees using optional filters.
   *
   * @param name optional case-insensitive full-name fragment
   * @param phone optional exact phone filter
   * @param accountId optional account identifier
   * @param active optional active-state filter
   * @param pageable requested page and sort order
   * @return the requested employee page
   */
  Page<EmployeeResponse> getEmployees(
      String name,
      String phone,
      Integer accountId,
      Boolean active,
      Pageable pageable);

  /**
   * Updates an employee and its account association.
   *
   * @param id employee identifier
   * @param request validated replacement data
   * @return the updated employee response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the employee or account does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     different profile uses the requested account, phone, or ID card
   */
  EmployeeResponse updateEmployee(Integer id, EmployeeUpdateRequest request);
}
