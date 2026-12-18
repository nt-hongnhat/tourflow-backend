package com.nthn.tourflowbackend.modules.location.service;

import com.nthn.tourflowbackend.modules.location.dto.DistrictCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.DistrictResponse;
import com.nthn.tourflowbackend.modules.location.dto.DistrictUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Defines transactional operations for active districts and their lifecycle.
 */
public interface DistrictService {

  /**
   * Creates a district under an active province.
   *
   * @param request validated district data
   * @return the created district response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the referenced province does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if its
   *     name already exists in the province
   */
  DistrictResponse createDistrict(DistrictCreateRequest request);

  /**
   * Soft deletes a district that has no active places.
   *
   * @param id district identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the district does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     district still has active places
   */
  void deleteDistrict(Integer id);

  /**
   * Loads an active district.
   *
   * @param id district identifier
   * @return the district response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the district is missing or soft deleted
   */
  DistrictResponse getDistrict(Integer id);

  /**
   * Searches active districts by optional province and name filters.
   *
   * @param provinceId optional province identifier
   * @param name optional case-insensitive name fragment
   * @param pageable requested page and sort order
   * @return the requested page of districts
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the specified province is missing
   */
  Page<DistrictResponse> getDistricts(
      Integer provinceId, String name, Pageable pageable);

  /**
   * Updates an active district and its province association.
   *
   * @param id district identifier
   * @param request validated replacement data
   * @return the updated district response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the district or referenced province is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     different active district has the requested name in that province
   */
  DistrictResponse updateDistrict(Integer id, DistrictUpdateRequest request);
}
