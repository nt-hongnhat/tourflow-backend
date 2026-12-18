package com.nthn.tourflowbackend.modules.location.service;

import com.nthn.tourflowbackend.modules.location.dto.PlaceCreateRequest;
import com.nthn.tourflowbackend.modules.location.dto.PlaceResponse;
import com.nthn.tourflowbackend.modules.location.dto.PlaceUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for active places and their lifecycle. */
public interface PlaceService {

  /**
   * Creates a place under an active district.
   *
   * @param request validated place data
   * @return the created place response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the referenced district does not exist
   */
  PlaceResponse createPlace(PlaceCreateRequest request);

  /**
   * Soft deletes an active place.
   *
   * @param id place identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the place does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if an
   *     active tour or itinerary references the place
   */
  void deletePlace(Integer id);

  /**
   * Loads an active place.
   *
   * @param id place identifier
   * @return the place response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the place is missing or soft deleted
   */
  PlaceResponse getPlace(Integer id);

  /**
   * Searches active places by optional district and name filters.
   *
   * @param districtId optional district identifier
   * @param name optional case-insensitive name fragment
   * @param pageable requested page and sort order
   * @return the requested page of places
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the specified district is missing
   */
  Page<PlaceResponse> getPlaces(
      Integer districtId, String name, Pageable pageable);

  /**
   * Updates an active place and its district association.
   *
   * @param id place identifier
   * @param request validated replacement data
   * @return the updated place response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the place or referenced district is missing
   */
  PlaceResponse updatePlace(Integer id, PlaceUpdateRequest request);
}
