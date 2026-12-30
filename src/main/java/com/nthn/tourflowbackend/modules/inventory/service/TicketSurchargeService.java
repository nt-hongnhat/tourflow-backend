package com.nthn.tourflowbackend.modules.inventory.service;

import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for ticket-to-surcharge assignments. */
public interface TicketSurchargeService {

  /**
   * Creates an assignment between active ticket and surcharge records.
   *
   * @param request validated composite-key fields
   * @return the persisted assignment response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if either referenced record does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     composite key already exists, including a soft-deleted assignment
   */
  TicketSurchargeResponse createAssignment(
      TicketSurchargeCreateRequest request);

  /**
   * Soft deletes an assignment by its composite key.
   *
   * @param id ticket and surcharge identifiers
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the active assignment does not exist
   */
  void deleteAssignment(TicketSurchargeId id);

  /**
   * Loads an active assignment by its composite key.
   *
   * @param id ticket and surcharge identifiers
   * @return the assignment response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the active assignment does not exist
   */
  TicketSurchargeResponse getAssignment(TicketSurchargeId id);

  /**
   * Searches active assignments by optional ticket and surcharge identifiers.
   *
   * @param tourTicketId optional ticket identifier
   * @param surchargeId optional surcharge identifier
   * @param pageable requested page and sort order
   * @return a page of assignment responses
   */
  Page<TicketSurchargeResponse> getAssignments(
      Integer tourTicketId, Integer surchargeId, Pageable pageable);

  /**
   * Moves an assignment to another composite key after validating both parents.
   *
   * @param id current ticket and surcharge identifiers
   * @param request replacement ticket and surcharge identifiers
   * @return the moved assignment response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the current assignment or a referenced parent does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     target composite key has ever been persisted
   */
  TicketSurchargeResponse updateAssignment(
      TicketSurchargeId id, TicketSurchargeUpdateRequest request);
}
