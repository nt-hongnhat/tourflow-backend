package com.nthn.tourflowbackend.modules.inventory.controller;

import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureUpdateRequest;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for tour departure management. */
public interface TourDepartureController {

  /**
   * Creates a departure linked to an active tour.
   *
   * @param request validated departure fields
   * @return the created departure with HTTP 201
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the tour is inactive
   */
  ResponseEntity<TourDepartureResponse> createDeparture(
      @Valid TourDepartureCreateRequest request);

  /**
   * Soft deletes a departure that has no active tickets.
   *
   * @param id departure identifier
   * @return an empty HTTP 204 response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the departure does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active tickets still reference the departure
   */
  ResponseEntity<Void> deleteDeparture(Integer id);

  /**
   * Loads an active departure by identifier.
   *
   * @param id departure identifier
   * @return the departure response with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the departure is missing or soft deleted
   */
  TourDepartureResponse getDeparture(Integer id);

  /**
   * Lists active departures matching optional filters.
   *
   * @param tourId optional tour identifier
   * @param departureDateFrom optional inclusive start date
   * @param departureDateTo optional inclusive end date
   * @param status optional departure status
   * @param pageable requested page and sort order
   * @return a page of departure responses with HTTP 200
   */
  Page<TourDepartureResponse> getDepartures(
      Integer tourId,
      LocalDate departureDateFrom,
      LocalDate departureDateTo,
      String status,
      Pageable pageable);

  /**
   * Replaces an active departure's editable fields.
   *
   * @param id departure identifier
   * @param request validated replacement fields
   * @return the updated departure with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the departure or referenced tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active tickets prevent changing the tour
   */
  ResponseEntity<TourDepartureResponse> updateDeparture(
      Integer id, @Valid TourDepartureUpdateRequest request);
}
