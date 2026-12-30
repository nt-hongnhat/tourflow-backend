package com.nthn.tourflowbackend.modules.inventory.service;

import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for ticket surcharges. */
public interface SurchargeService {

  /**
   * Creates a surcharge after checking its name is unique.
   *
   * @param request validated surcharge fields
   * @return the persisted surcharge response
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     name is already in use
   */
  SurchargeResponse createSurcharge(SurchargeCreateRequest request);

  /**
   * Soft deletes a surcharge that is not linked to active tickets.
   *
   * @param id surcharge identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the surcharge does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active ticket links still reference the surcharge
   */
  void deleteSurcharge(Integer id);

  /**
   * Loads an active surcharge.
   *
   * @param id surcharge identifier
   * @return the surcharge response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the surcharge is missing or soft deleted
   */
  SurchargeResponse getSurcharge(Integer id);

  /**
   * Searches active surcharges by an optional name fragment.
   *
   * @param name optional case-insensitive name fragment
   * @param pageable requested page and sort order
   * @return a page of surcharge responses
   */
  Page<SurchargeResponse> getSurcharges(String name, Pageable pageable);

  /**
   * Updates surcharge fields while preserving name uniqueness.
   *
   * @param id surcharge identifier
   * @param request validated replacement fields
   * @return the updated surcharge response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the surcharge does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     new name belongs to another surcharge
   */
  SurchargeResponse updateSurcharge(Integer id, SurchargeUpdateRequest request);
}
