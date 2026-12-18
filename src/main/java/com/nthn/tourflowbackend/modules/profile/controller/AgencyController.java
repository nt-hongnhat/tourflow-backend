package com.nthn.tourflowbackend.modules.profile.controller;

import com.nthn.tourflowbackend.modules.profile.dto.AgencyCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyResponse;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for agency management. */
public interface AgencyController {

  /**
   * Creates an agency after request validation.
   *
   * @param request validated agency fields
   * @return the created agency response
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     phone number is already assigned
   */
  ResponseEntity<AgencyResponse> createAgency(
      @Valid AgencyCreateRequest request);

  /**
   * Soft deletes an agency.
   *
   * @param id agency identifier
   * @return an HTTP 204 response with no body
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the agency is missing
   */
  ResponseEntity<Void> deleteAgency(Integer id);

  /**
   * Lists agencies matching the supplied filters.
   *
   * @param name optional agency-name fragment
   * @param phone optional exact phone filter
   * @param active optional active-state filter
   * @param pageable requested page and sort order
   * @return the paginated agency response
   */
  Page<AgencyResponse> getAgencies(
      String name, String phone, Boolean active, Pageable pageable);

  /**
   * Loads an active agency.
   *
   * @param id agency identifier
   * @return the agency response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the agency is missing
   */
  AgencyResponse getAgency(Integer id);

  /**
   * Updates an agency after request validation.
   *
   * @param id agency identifier
   * @param request validated replacement fields
   * @return the updated agency response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the agency is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     different agency uses the phone number
   */
  ResponseEntity<AgencyResponse> updateAgency(
      Integer id, @Valid AgencyUpdateRequest request);
}
