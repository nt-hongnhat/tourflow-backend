package com.nthn.tourflowbackend.modules.inventory.service;

import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for tour ticket inventory. */
public interface TourTicketService {

  /**
   * Creates a ticket linked to an active departure and agency.
   *
   * @param request validated ticket fields
   * @return the persisted ticket response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if either referenced record does not exist
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the agency is inactive
   */
  TourTicketResponse createTicket(TourTicketCreateRequest request);

  /**
   * Soft deletes a ticket that has no active bookings or surcharge links.
   *
   * @param id ticket identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the ticket does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active booking details or surcharge links reference the ticket
   */
  void deleteTicket(Integer id);

  /**
   * Loads an active ticket.
   *
   * @param id ticket identifier
   * @return the ticket response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the ticket is missing or soft deleted
   */
  TourTicketResponse getTicket(Integer id);

  /**
   * Searches active tickets with optional parent and name filters.
   *
   * @param departureId optional departure identifier
   * @param agencyId optional agency identifier
   * @param name optional case-insensitive name fragment
   * @param pageable requested page and sort order
   * @return a page of ticket responses
   */
  Page<TourTicketResponse> getTickets(
      Integer departureId, Integer agencyId, String name, Pageable pageable);

  /**
   * Updates ticket fields and validates its departure and agency references.
   *
   * @param id ticket identifier
   * @param request validated replacement fields
   * @return the updated ticket response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the ticket or a referenced record does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     bookings prevent reassignment or the requested quantity is below the
   *     quantity already booked
   */
  TourTicketResponse updateTicket(Integer id, TourTicketUpdateRequest request);
}
