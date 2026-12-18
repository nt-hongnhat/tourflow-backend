package com.nthn.tourflowbackend.modules.tour.controller;

import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourDestinationUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for tour destinations. */
public interface TourDestinationController {

  /**
   * Creates a tour-to-place association.
   *
   * @param request validated parent identifiers and visit order
   * @return the created association with HTTP 201
   */
  ResponseEntity<TourDestinationResponse> createTourDestination(
      @Valid TourDestinationCreateRequest request);

  /**
   * Soft deletes an association addressed by its composite key.
   *
   * @param tourId tour identifier
   * @param placeId place identifier
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteTourDestination(Integer tourId, Integer placeId);

  /**
   * Loads an active association addressed by its composite key.
   *
   * @param tourId tour identifier
   * @param placeId place identifier
   * @return the destination response with HTTP 200
   */
  TourDestinationResponse getTourDestination(Integer tourId, Integer placeId);

  /**
   * Lists active associations matching optional tour and place identifiers.
   *
   * @param tourId optional tour identifier
   * @param placeId optional place identifier
   * @param pageable requested page and sort order
   * @return a page of destination responses with HTTP 200
   */
  Page<TourDestinationResponse> getTourDestinations(
      Integer tourId, Integer placeId, Pageable pageable);

  /**
   * Updates visit order without changing either key component.
   *
   * @param tourId tour identifier
   * @param placeId place identifier
   * @param request replacement values with unchanged key fields
   * @return the updated destination with HTTP 200
   */
  ResponseEntity<TourDestinationResponse> updateTourDestination(
      Integer tourId,
      Integer placeId,
      @Valid TourDestinationUpdateRequest request);
}
