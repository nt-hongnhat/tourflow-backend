package com.nthn.tourflowbackend.modules.inventory.controller;

import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for tour ticket inventory management. */
public interface TourTicketController {

  /**
   * Creates a ticket linked to an active departure and agency.
   *
   * @param request validated ticket fields
   * @return the created ticket with HTTP 201
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if either referenced record does not exist
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the agency is inactive
   */
  ResponseEntity<TourTicketResponse> createTicket(
      @Valid TourTicketCreateRequest request);

  /**
   * Soft deletes a ticket that has no active booking details or surcharge
   * links.
   *
   * @param id ticket identifier
   * @return an empty HTTP 204 response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the ticket does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active booking details or surcharge links reference it
   */
  ResponseEntity<Void> deleteTicket(Integer id);

  /**
   * Loads an active ticket by identifier.
   *
   * @param id ticket identifier
   * @return the ticket response with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the ticket is missing or soft deleted
   */
  TourTicketResponse getTicket(Integer id);

  /**
   * Lists active tickets matching optional parent and name filters.
   *
   * @param departureId optional departure identifier
   * @param agencyId optional agency identifier
   * @param name optional case-insensitive name fragment
   * @param pageable requested page and sort order
   * @return a page of ticket responses with HTTP 200
   */
  Page<TourTicketResponse> getTickets(
      Integer departureId, Integer agencyId, String name, Pageable pageable);

  /**
   * Replaces an active ticket's editable fields.
   *
   * @param id ticket identifier
   * @param request validated replacement fields
   * @return the updated ticket with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the ticket or a referenced record does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active bookings prevent reassignment or the new quantity is below the
   *     quantity already booked
   */
  ResponseEntity<TourTicketResponse> updateTicket(
      Integer id, @Valid TourTicketUpdateRequest request);
}
