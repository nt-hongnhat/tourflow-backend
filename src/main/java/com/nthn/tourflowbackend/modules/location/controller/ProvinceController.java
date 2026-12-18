package com.nthn.tourflowbackend.modules.location.controller;

import com.nthn.tourflowbackend.modules.location.dto.ProvinceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceResponse;
import com.nthn.tourflowbackend.modules.location.dto.ProvinceUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/**
 * Defines the HTTP contract for province management.
 *
 * <p>Successful response bodies are wrapped by the global response advice;
 * delete endpoints return HTTP 204 with no body.
 */
public interface ProvinceController {

  /**
   * Creates a province after request validation.
   *
   * @param request validated province fields
   * @return the created province response
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     name is already in use
   */
  ResponseEntity<ProvinceResponse> createProvince(
      @Valid ProvinceCreateRequest request);

  /**
   * Soft deletes a province.
   *
   * @param id province identifier
   * @return an HTTP 204 response with no body
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the province is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active districts still reference it
   */
  ResponseEntity<Void> deleteProvince(Integer id);

  /**
   * Loads an active province.
   *
   * @param id province identifier
   * @return the province response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the province is missing
   */
  ProvinceResponse getProvince(Integer id);

  /**
   * Lists active provinces matching the supplied filter.
   *
   * @param name optional province-name fragment
   * @param pageable page and sort request
   * @return the paginated province response
   */
  Page<ProvinceResponse> getProvinces(String name, Pageable pageable);

  /**
   * Updates a province after request validation.
   *
   * @param id province identifier
   * @param request validated replacement fields
   * @return the updated province response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the province is missing
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     name is already in use
   */
  ResponseEntity<ProvinceResponse> updateProvince(
      Integer id, @Valid ProvinceUpdateRequest request);
}
