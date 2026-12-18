package com.nthn.tourflowbackend.modules.profile.service;

import com.nthn.tourflowbackend.modules.profile.dto.CustomerCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerResponse;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines operations for customers linked to active accounts. */
public interface CustomerService {

  /**
   * Creates a customer linked to an active account.
   *
   * @param request validated customer data with account identifier
   * @return the created customer response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the account does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     account, phone, or ID card is already assigned
   */
  CustomerResponse createCustomer(CustomerCreateRequest request);

  /**
   * Soft deletes an active customer and updates its deletion audit fields.
   *
   * @param id customer identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the customer does not exist
   */
  void deleteCustomer(Integer id);

  /**
   * Loads an active customer.
   *
   * @param id customer identifier
   * @return the customer response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the customer does not exist
   */
  CustomerResponse getCustomer(Integer id);

  /**
   * Searches active customers using optional filters.
   *
   * @param name optional case-insensitive full-name fragment
   * @param phone optional exact phone filter
   * @param accountId optional account identifier
   * @param active optional active-state filter
   * @param pageable requested page and sort order
   * @return the requested customer page
   */
  Page<CustomerResponse> getCustomers(
      String name,
      String phone,
      Integer accountId,
      Boolean active,
      Pageable pageable);

  /**
   * Loads the active customer linked to an account.
   *
   * @param accountId authenticated account identifier
   * @return the customer's response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if no active customer exists for the account
   */
  CustomerResponse getOwnCustomer(Integer accountId);

  /**
   * Updates a customer and its account association.
   *
   * @param id customer identifier
   * @param request validated replacement data
   * @return the updated customer response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the customer or account does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     different profile uses the requested account, phone, or ID card
   */
  CustomerResponse updateCustomer(Integer id, CustomerUpdateRequest request);

  /**
   * Updates only the authenticated account's customer.
   *
   * @param accountId authenticated account identifier
   * @param request validated replacement data
   * @return the updated customer response
   * @throws
   *     com.nthn.tourflowbackend.common.exception.ForbiddenOperationException
   *     if the request attempts to change profile ownership
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if no customer exists for the account
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     unique profile field is already assigned
   */
  CustomerResponse updateOwnCustomer(
      Integer accountId, CustomerUpdateRequest request);
}
