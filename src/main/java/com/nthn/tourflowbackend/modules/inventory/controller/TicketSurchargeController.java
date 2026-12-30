package com.nthn.tourflowbackend.modules.inventory.controller;

import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for ticket-to-surcharge assignments. */
public interface TicketSurchargeController {

  /**
   * Creates an assignment between active tickets and surcharges.
   *
   * @param request validated composite-key fields
   * @return the created assignment with HTTP 201
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if either referenced record does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     composite key already exists, including a soft-deleted assignment
   */
  ResponseEntity<TicketSurchargeResponse> createAssignment(
      @Valid TicketSurchargeCreateRequest request);

  /**
   * Soft deletes an assignment by its composite key.
   *
   * @param tourTicketId ticket identifier
   * @param surchargeId surcharge identifier
   * @return an empty HTTP 204 response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the active assignment does not exist
   */
  ResponseEntity<Void> deleteAssignment(
      Integer tourTicketId, Integer surchargeId);

  /**
   * Loads an active assignment by its composite key.
   *
   * @param tourTicketId ticket identifier
   * @param surchargeId surcharge identifier
   * @return the assignment response with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the active assignment does not exist
   */
  TicketSurchargeResponse getAssignment(
      Integer tourTicketId, Integer surchargeId);

  /**
   * Lists active assignments matching optional composite-key filters.
   *
   * @param tourTicketId optional ticket identifier
   * @param surchargeId optional surcharge identifier
   * @param pageable requested page and sort order
   * @return a page of assignment responses with HTTP 200
   */
  Page<TicketSurchargeResponse> getAssignments(
      Integer tourTicketId, Integer surchargeId, Pageable pageable);

  /**
   * Moves an assignment to a validated target composite key.
   *
   * @param tourTicketId current ticket identifier
   * @param surchargeId current surcharge identifier
   * @param request validated target key
   * @return the updated assignment with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the current assignment or a referenced parent does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     target composite key has already been persisted
   */
  ResponseEntity<TicketSurchargeResponse> updateAssignment(
      Integer tourTicketId,
      Integer surchargeId,
      @Valid TicketSurchargeUpdateRequest request);
}
