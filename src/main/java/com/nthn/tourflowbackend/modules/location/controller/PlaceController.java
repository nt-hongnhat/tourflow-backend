package com.nthn.tourflowbackend.modules.location.controller;

import com.nthn.tourflowbackend.modules.location.dto.PlaceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.PlaceResponse;
import com.nthn.tourflowbackend.modules.location.dto.PlaceUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for place management. */
public interface PlaceController {

  /**
   * Creates a place after request validation.
   *
   * @param request validated place fields
   * @return the created place response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if its district is missing
   */
  ResponseEntity<PlaceResponse> createPlace(@Valid PlaceCreateRequest request);

  /**
   * Soft deletes a place.
   *
   * @param id place identifier
   * @return an HTTP 204 response with no body
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the place is missing
   */
  ResponseEntity<Void> deletePlace(Integer id);

  /**
   * Loads an active place.
   *
   * @param id place identifier
   * @return the place response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the place is missing
   */
  PlaceResponse getPlace(Integer id);

  /**
   * Lists active places matching the supplied filters.
   *
   * @param districtId optional district identifier
   * @param name optional place-name fragment
   * @param pageable requested page and sort order
   * @return the paginated place response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the specified district is missing
   */
  Page<PlaceResponse> getPlaces(
      Integer districtId, String name, Pageable pageable);

  /**
   * Updates a place after request validation.
   *
   * @param id place identifier
   * @param request validated replacement fields
   * @return the updated place response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the place or its district is missing
   */
  ResponseEntity<PlaceResponse> updatePlace(
      Integer id, @Valid PlaceUpdateRequest request);
}
