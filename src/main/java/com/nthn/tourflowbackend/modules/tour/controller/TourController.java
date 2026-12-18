package com.nthn.tourflowbackend.modules.tour.controller;

import com.nthn.tourflowbackend.modules.tour.dto.TourCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for tour catalog management. */
public interface TourController {

  /**
   * Creates a tour after validating duration and active references.
   *
   * @param request validated tour fields
   * @return the created tour with HTTP 201
   */
  ResponseEntity<TourResponse> createTour(@Valid TourCreateRequest request);

  /**
   * Soft deletes a tour that has no active dependents.
   *
   * @param id tour identifier
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteTour(Integer id);

  /**
   * Loads an active tour by its identifier.
   *
   * @param id tour identifier
   * @return the tour response with HTTP 200
   */
  TourResponse getTour(Integer id);

  /**
   * Lists tours matching optional group, place, name, and activity filters.
   *
   * @param tourGroupId optional group identifier
   * @param departurePlaceId optional departure-place identifier
   * @param destinationPlaceId optional destination-place identifier
   * @param name optional tour-name fragment
   * @param active optional activity-state filter
   * @param pageable requested page and sort order
   * @return a page of tour responses with HTTP 200
   */
  Page<TourResponse> getTours(
      Integer tourGroupId,
      Integer departurePlaceId,
      Integer destinationPlaceId,
      String name,
      Boolean active,
      Pageable pageable);

  /**
   * Replaces a tour's editable fields after reference validation.
   *
   * @param id tour identifier
   * @param request validated replacement fields
   * @return the updated tour with HTTP 200
   */
  ResponseEntity<TourResponse> updateTour(
      Integer id, @Valid TourUpdateRequest request);
}
