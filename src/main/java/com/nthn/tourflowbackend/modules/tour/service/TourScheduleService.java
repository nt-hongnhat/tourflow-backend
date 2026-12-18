package com.nthn.tourflowbackend.modules.tour.service;

import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleCreateRequest;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleResponse;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Defines transactional operations for per-day tour schedules. */
public interface TourScheduleService {

  /**
   * Creates a schedule after validating its tour and unique day number.
   *
   * @param request validated schedule fields and tour identifier
   * @return the created schedule response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     day number is already assigned in the tour
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the day exceeds the tour duration
   */
  TourScheduleResponse createTourSchedule(TourScheduleCreateRequest request);

  /**
   * Soft deletes an active schedule.
   *
   * @param id schedule identifier
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the schedule does not exist
   */
  void deleteTourSchedule(Integer id);

  /**
   * Loads an active schedule.
   *
   * @param id schedule identifier
   * @return the schedule response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the schedule is missing or soft deleted
   */
  TourScheduleResponse getTourSchedule(Integer id);

  /**
   * Searches active schedules by optional tour and day filters.
   *
   * @param tourId optional parent tour identifier
   * @param dayNumber optional day number
   * @param pageable requested page and sort order
   * @return the requested page of schedule responses
   */
  Page<TourScheduleResponse> getTourSchedules(
      Integer tourId, Integer dayNumber, Pageable pageable);

  /**
   * Updates a schedule after validating its tour and unique day number.
   *
   * @param id schedule identifier
   * @param request validated replacement fields
   * @return the updated schedule response
   * @throws com.nthn.tourflowbackend.common.exception.ResourceNotFoundException
   *     if the schedule or tour does not exist
   * @throws com.nthn.tourflowbackend.common.exception.ConflictException if the
   *     day number is already assigned to another schedule
   * @throws com.nthn.tourflowbackend.common.exception.InvalidStateException if
   *     the day exceeds the tour duration
   */
  TourScheduleResponse updateTourSchedule(
      Integer id, TourScheduleUpdateRequest request);
}
