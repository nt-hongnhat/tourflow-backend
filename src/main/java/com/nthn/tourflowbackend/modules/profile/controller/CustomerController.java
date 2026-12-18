package com.nthn.tourflowbackend.modules.profile.controller;

import com.nthn.tourflowbackend.common.audit.AccountPrincipal;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerResponse;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for customer management. */
public interface CustomerController {

  /**
   * Creates a customer linked to an active account.
   *
   * @param request validated customer fields
   * @return the created customer response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the account is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     unique profile field or account mapping is already assigned
   */
  ResponseEntity<CustomerResponse> createCustomer(
      @Valid CustomerCreateRequest request);

  /**
   * Soft deletes a customer.
   *
   * @param id customer identifier
   * @return an HTTP 204 response with no body
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the customer is missing
   */
  ResponseEntity<Void> deleteCustomer(Integer id);

  /**
   * Loads an active customer.
   *
   * @param id customer identifier
   * @return the customer response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the customer is missing
   */
  CustomerResponse getCustomer(Integer id);

  /**
   * Lists customers matching the supplied filters.
   *
   * @param name optional full-name fragment
   * @param phone optional exact phone filter
   * @param accountId optional account identifier
   * @param active optional active-state filter
   * @param pageable requested page and sort order
   * @return the paginated customer response
   */
  Page<CustomerResponse> getCustomers(
      String name,
      String phone,
      Integer accountId,
      Boolean active,
      Pageable pageable);

  /**
   * Loads the customer linked to the authenticated account.
   *
   * @param principal authenticated account principal
   * @return the caller's customer response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the account has no active customer
   */
  CustomerResponse getOwnCustomer(AccountPrincipal principal);

  /**
   * Updates a customer.
   *
   * @param id customer identifier
   * @param request validated replacement fields
   * @return the updated customer response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the customer or account is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     unique profile field or account mapping is already assigned
   */
  ResponseEntity<CustomerResponse> updateCustomer(
      Integer id, @Valid CustomerUpdateRequest request);

  /**
   * Updates only the customer owned by the authenticated account.
   *
   * @param principal authenticated account principal
   * @param request validated replacement fields
   * @return the caller's updated customer response
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the requested account association changes ownership
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the caller has no active customer
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     unique profile field is already assigned
   */
  ResponseEntity<CustomerResponse> updateOwnCustomer(
      AccountPrincipal principal, @Valid CustomerUpdateRequest request);
}
