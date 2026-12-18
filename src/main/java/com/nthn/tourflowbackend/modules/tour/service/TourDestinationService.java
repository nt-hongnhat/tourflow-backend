package com.nthn.tourflowbackend.modules.tour.service;

import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationUpdateRequest;
import com.nthn.tourflowbackend.modules.tour.model.TourDestinationId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines operations for the composite-key tour-to-place association. */
public interface TourDestinationService {

  /**
   * Creates a destination after validating both parents and visit order.
   *
   * @param request validated tour, place, and visit-order values
   * @return the created destination response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour or place does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     composite key or visit order already exists
   */
  TourDestinationResponse createTourDestination(
      TourDestinationCreateRequest request);

  /**
   * Soft deletes the active destination identified by its composite key.
   *
   * @param id tour/place composite identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the destination does not exist
   */
  void deleteTourDestination(TourDestinationId id);

  /**
   * Loads an active destination by tour and place identifiers.
   *
   * @param id tour/place composite identifier
   * @return the destination response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the destination does not exist
   */
  TourDestinationResponse getTourDestination(TourDestinationId id);

  /**
   * Searches active destinations by optional tour and place identifiers.
   *
   * @param tourId optional tour identifier
   * @param placeId optional place identifier
   * @param pageable requested page and sort order
   * @return the requested page of destination responses
   */
  Page<TourDestinationResponse> getTourDestinations(
      Integer tourId, Integer placeId, Pageable pageable);

  /**
   * Updates visit order without changing the composite primary key.
   *
   * @param id immutable tour/place composite identifier
   * @param request validated replacement visit order and unchanged key values
   * @return the updated destination response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the destination or either parent does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     visit order is already used by another destination in the tour
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the request attempts to change either key component
   */
  TourDestinationResponse updateTourDestination(
      TourDestinationId id, TourDestinationUpdateRequest request);
}
