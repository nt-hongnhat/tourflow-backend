package com.nthn.tourflowbackend.modules.inventory.service;

import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourDepartureUpdateRequest;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for scheduled tour departures. */
public interface TourDepartureService {

  /**
   * Creates a departure linked to an active tour.
   *
   * @param request validated departure fields
   * @return the persisted departure response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the referenced tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the referenced tour is inactive
   */
  TourDepartureResponse createDeparture(TourDepartureCreateRequest request);

  /**
   * Soft deletes a departure that has no active tickets.
   *
   * @param id departure identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the departure does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active tickets still reference the departure
   */
  void deleteDeparture(Integer id);

  /**
   * Loads an active departure.
   *
   * @param id departure identifier
   * @return the departure response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the departure is missing or soft deleted
   */
  TourDepartureResponse getDeparture(Integer id);

  /**
   * Searches active departures using optional tour, date, and status filters.
   *
   * @param tourId optional tour identifier
   * @param departureDateFrom optional inclusive start date
   * @param departureDateTo optional inclusive end date
   * @param status optional departure status
   * @param pageable requested page and sort order
   * @return a page of departure responses
   */
  Page<TourDepartureResponse> getDepartures(
      Integer tourId,
      LocalDate departureDateFrom,
      LocalDate departureDateTo,
      String status,
      Pageable pageable);

  /**
   * Updates an active departure and validates its tour reference.
   *
   * @param id departure identifier
   * @param request validated replacement fields
   * @return the updated departure response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the departure or referenced tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     changing the tour would invalidate active tickets
   */
  TourDepartureResponse updateDeparture(
      Integer id, TourDepartureUpdateRequest request);
}
