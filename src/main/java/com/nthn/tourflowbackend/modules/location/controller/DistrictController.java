package com.nthn.tourflowbackend.modules.location.controller;

import com.nthn.tourflowbackend.modules.location.dto.DistrictCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.DistrictResponse;
import com.nthn.tourflowbackend.modules.location.dto.DistrictUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for district management. */
public interface DistrictController {

  /**
   * Creates a district after request validation.
   *
   * @param request validated district fields
   * @return the created district response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if its province is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     district name already exists in the province
   */
  ResponseEntity<DistrictResponse> createDistrict(
      @Valid DistrictCreateRequest request);

  /**
   * Soft deletes a district.
   *
   * @param id district identifier
   * @return an HTTP 204 response with no body
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the district is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active places still reference it
   */
  ResponseEntity<Void> deleteDistrict(Integer id);

  /**
   * Loads an active district.
   *
   * @param id district identifier
   * @return the district response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the district is missing
   */
  DistrictResponse getDistrict(Integer id);

  /**
   * Lists active districts matching the supplied filters.
   *
   * @param provinceId optional province identifier
   * @param name optional district-name fragment
   * @param pageable requested page and sort order
   * @return the paginated district response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the specified province is missing
   */
  Page<DistrictResponse> getDistricts(
      Integer provinceId, String name, Pageable pageable);

  /**
   * Updates a district after request validation.
   *
   * @param id district identifier
   * @param request validated replacement fields
   * @return the updated district response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the district or its province is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if its
   *     name already exists in the province
   */
  ResponseEntity<DistrictResponse> updateDistrict(
      Integer id, @Valid DistrictUpdateRequest request);
}
