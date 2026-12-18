package com.nthn.tourflowbackend.modules.profile.service;

import com.nthn.tourflowbackend.modules.profile.dto.AgencyCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyResponse;
import com.nthn.tourflowbackend.modules.profile.dto.AgencyUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Defines agency operations; reads are active-only and deletes are soft
 * deletes.
 */
public interface AgencyService {

  /**
   * Creates an agency after checking its phone number.
   *
   * @param request validated agency data
   * @return the created agency response
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     phone number is already in use
   */
  AgencyResponse createAgency(AgencyCreateRequest request);

  /**
   * Soft deletes an active agency and updates its deletion audit fields.
   *
   * @param id agency identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the agency does not exist
   */
  void deleteAgency(Integer id);

  /**
   * Searches active agencies using optional name, phone, and active filters.
   *
   * @param name optional case-insensitive name fragment
   * @param phone optional exact phone filter
   * @param active optional active-state filter
   * @param pageable requested page and sort order
   * @return the requested agency page
   */
  Page<AgencyResponse> getAgencies(
      String name, String phone, Boolean active, Pageable pageable);

  /**
   * Loads an active agency.
   *
   * @param id agency identifier
   * @return the agency response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the agency does not exist
   */
  AgencyResponse getAgency(Integer id);

  /**
   * Updates an active agency.
   *
   * @param id agency identifier
   * @param request validated replacement data
   * @return the updated agency response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the agency does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     different agency uses the requested phone number
   */
  AgencyResponse updateAgency(Integer id, AgencyUpdateRequest request);
}
