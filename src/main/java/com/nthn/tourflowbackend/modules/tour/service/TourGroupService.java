package com.nthn.tourflowbackend.modules.tour.service;

import com.nthn.tourflowbackend.modules.tour.dto.TourGroupCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourGroupUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for tour groups. */
public interface TourGroupService {

  /**
   * Creates a tour group beneath an active category.
   *
   * @param request validated group fields and category identifier
   * @return the created group response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the category does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     slug is already in use
   */
  TourGroupResponse createTourGroup(TourGroupCreateRequest request);

  /**
   * Soft deletes a tour group with no active tour or news references.
   *
   * @param id group identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the group does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if
   *     active tours or news still reference it
   */
  void deleteTourGroup(Integer id);

  /**
   * Loads an active tour group.
   *
   * @param id group identifier
   * @return the group response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the group is missing or soft deleted
   */
  TourGroupResponse getTourGroup(Integer id);

  /**
   * Searches active groups by optional category, name, and slug filters.
   *
   * @param categoryId optional active category identifier
   * @param name optional case-insensitive group-name fragment
   * @param slug optional case-insensitive slug fragment
   * @param pageable requested page and sort order
   * @return the requested page of group responses
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the specified category does not exist
   */
  Page<TourGroupResponse> getTourGroups(
      Integer categoryId, String name, String slug, Pageable pageable);

  /**
   * Updates an active group and validates its category and unique slug.
   *
   * @param id group identifier
   * @param request validated replacement fields
   * @return the updated group response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the group or requested category does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     slug belongs to another group
   */
  TourGroupResponse updateTourGroup(Integer id, TourGroupUpdateRequest request);
}
