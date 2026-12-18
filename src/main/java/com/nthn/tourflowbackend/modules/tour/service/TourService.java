package com.nthn.tourflowbackend.modules.tour.service;

import com.nthn.tourflowbackend.modules.tour.dto.TourCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for tours and their catalog lifecycle. */
public interface TourService {

  /**
   * Creates a tour after validating duration and active references.
   *
   * @param request validated tour fields and parent identifiers
   * @return the created tour response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if a referenced group or place does not exist
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the duration is inconsistent
   */
  TourResponse createTour(TourCreateRequest request);

  /**
   * Soft deletes a tour that has no active dependent records.
   *
   * @param id tour identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active destinations, images, schedules, departures, or feedback remain
   */
  void deleteTour(Integer id);

  /**
   * Loads an active tour.
   *
   * @param id tour identifier
   * @return the tour response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour is missing or soft deleted
   */
  TourResponse getTour(Integer id);

  /**
   * Searches active tours using optional catalog filters.
   *
   * @param tourGroupId optional tour-group identifier
   * @param departurePlaceId optional departure-place identifier
   * @param destinationPlaceId optional destination-place identifier
   * @param name optional case-insensitive tour-name fragment
   * @param active optional activity-state filter
   * @param pageable requested page and sort order
   * @return the requested page of tour responses
   */
  Page<TourResponse> getTours(
      Integer tourGroupId,
      Integer departurePlaceId,
      Integer destinationPlaceId,
      String name,
      Boolean active,
      Pageable pageable);

  /**
   * Updates a tour after validating duration and active references.
   *
   * @param id tour identifier
   * @param request validated replacement fields
   * @return the updated tour response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour or a referenced group/place does not exist
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the duration is inconsistent
   */
  TourResponse updateTour(Integer id, TourUpdateRequest request);
}
