package com.nthn.tourflowbackend.modules.inventory.controller;

import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for surcharge catalog management. */
public interface SurchargeController {

  /**
   * Creates a surcharge with a unique name.
   *
   * @param request validated surcharge fields
   * @return the created surcharge with HTTP 201
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     surcharge name is already in use
   */
  ResponseEntity<SurchargeResponse> createSurcharge(
      @Valid SurchargeCreateRequest request);

  /**
   * Soft deletes a surcharge that is not assigned to active tickets.
   *
   * @param id surcharge identifier
   * @return an empty HTTP 204 response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the surcharge does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active ticket assignments still reference it
   */
  ResponseEntity<Void> deleteSurcharge(Integer id);

  /**
   * Loads an active surcharge by identifier.
   *
   * @param id surcharge identifier
   * @return the surcharge response with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the surcharge is missing or soft deleted
   */
  SurchargeResponse getSurcharge(Integer id);

  /**
   * Lists active surcharges matching an optional name filter.
   *
   * @param name optional case-insensitive name fragment
   * @param pageable requested page and sort order
   * @return a page of surcharge responses with HTTP 200
   */
  Page<SurchargeResponse> getSurcharges(String name, Pageable pageable);

  /**
   * Replaces an active surcharge's editable fields.
   *
   * @param id surcharge identifier
   * @param request validated replacement fields
   * @return the updated surcharge with HTTP 200
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the surcharge does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     new name belongs to another surcharge
   */
  ResponseEntity<SurchargeResponse> updateSurcharge(
      Integer id, @Valid SurchargeUpdateRequest request);
}
