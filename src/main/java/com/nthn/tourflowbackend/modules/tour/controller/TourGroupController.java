package com.nthn.tourflowbackend.modules.tour.controller;

import com.nthn.tourflowbackend.modules.tour.dto.TourGroupCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

/** Defines the HTTP contract for tour-group management. */
public interface TourGroupController {

  /**
   * Creates a group within an active category.
   *
   * @param request validated group fields
   * @return the created group with HTTP 201
   */
  ResponseEntity<TourGroupResponse> createTourGroup(
      @Valid TourGroupCreateRequest request);

  /**
   * Soft deletes a group with no active tour or news references.
   *
   * @param id group identifier
   * @return an empty HTTP 204 response
   */
  ResponseEntity<Void> deleteTourGroup(Integer id);

  /**
   * Loads an active group by its identifier.
   *
   * @param id group identifier
   * @return the group response with HTTP 200
   */
  TourGroupResponse getTourGroup(Integer id);

  /**
   * Lists active groups matching optional category and text filters.
   *
   * @param categoryId optional category identifier
   * @param name optional group-name fragment
   * @param slug optional slug fragment
   * @param pageable requested page and sort order
   * @return a page of group responses with HTTP 200
   */
  Page<TourGroupResponse> getTourGroups(
      Integer categoryId, String name, String slug, Pageable pageable);

  /**
   * Replaces an active group's editable fields.
   *
   * @param id group identifier
   * @param request validated replacement fields
   * @return the updated group with HTTP 200
   */
  ResponseEntity<TourGroupResponse> updateTourGroup(
      Integer id, @Valid TourGroupUpdateRequest request);
}
