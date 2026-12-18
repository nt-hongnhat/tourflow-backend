package com.nthn.tourflowbackend.modules.location.service;

import com.nthn.tourflowbackend.modules.location.dto.ProvinceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceResponse;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Defines transactional operations for active provinces and their lifecycle.
 */
public interface ProvinceService {

  /**
   * Creates a province after checking its unique name.
   *
   * @param request validated province data
   * @return the created province response
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     active province name already exists
   */
  ProvinceResponse createProvince(ProvinceCreateRequest request);

  /**
   * Soft deletes a province that has no active districts.
   *
   * @param id province identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the province does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     province still has active districts
   */
  void deleteProvince(Integer id);

  /**
   * Loads an active province.
   *
   * @param id province identifier
   * @return the province response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the province is missing or soft deleted
   */
  ProvinceResponse getProvince(Integer id);

  /**
   * Searches active provinces by an optional name fragment.
   *
   * @param name optional case-insensitive name fragment
   * @param pageable requested page and sort order
   * @return the requested page of provinces
   */
  Page<ProvinceResponse> getProvinces(String name, Pageable pageable);

  /**
   * Updates an active province after checking its unique name.
   *
   * @param id province identifier
   * @param request validated replacement data
   * @return the updated province response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the province does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if a
   *     different active province has the requested name
   */
  ProvinceResponse updateProvince(Integer id, ProvinceUpdateRequest request);
}
